package com.example.comp2000cw1;

import android.Manifest;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import android.content.pm.PackageManager;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.comp2000cw1.notifications.NotificationHelper;


public class LoginActivity extends AppCompatActivity {
    EditText username;
    EditText password;
    Button loginButton;
    static String Role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check for notification permission on Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

        setContentView(R.layout.activity_login);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);
        loginButton.setOnClickListener(view -> {
            String enteredUsername = username.getText().toString();
            String enteredPassword = password.getText().toString();

            if (enteredUsername.equals("user") && enteredPassword.equals("1234")) {
                Role = "user";
                NotificationHelper.showNotification(LoginActivity.this, "Employee Login", "Success");
                Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
            } else if (enteredUsername.equals("admin") && enteredPassword.equals("1234")) {
                Role = "admin";
                NotificationHelper.showNotification(LoginActivity.this, "Admin Login", "Success");
                Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
            } else {
                NotificationHelper.showNotification(LoginActivity.this, "Failed Login Attempt", "Please try again");
                Toast.makeText(LoginActivity.this, "Login Failed!", Toast.LENGTH_SHORT).show();
                return; // Exit the method if login fails
            }

            // Proceed to the next activity after a successful login
            Intent intent = new Intent(LoginActivity.this, HomescreenActivity.class);
            intent.putExtra("Role", Role); // Pass the role to the next activity
            startActivity(intent);
        });
    }


    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (!isGranted) {
                    Toast.makeText(LoginActivity.this, "Notifications Disabled", Toast.LENGTH_SHORT).show();
                    // Notify user about permission denial
                }
            });
}