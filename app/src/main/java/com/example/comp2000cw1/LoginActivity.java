package com.example.comp2000cw1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
public class LoginActivity extends AppCompatActivity {
    EditText username;
    EditText password;
    Button loginButton;
    static String Role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);
        loginButton.setOnClickListener(view -> {
            String enteredUsername = username.getText().toString();
            String enteredPassword = password.getText().toString();

            if (enteredUsername.equals("user") && enteredPassword.equals("1234")) {
                Role = "user";
                Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
            } else if (enteredUsername.equals("admin") && enteredPassword.equals("1234")) {
                Role = "admin";
                Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(LoginActivity.this, "Login Failed!", Toast.LENGTH_SHORT).show();
                return; // Exit the method if login fails
            }

            // Proceed to the next activity after a successful login
            Intent intent = new Intent(LoginActivity.this, HomescreenActivity.class);
            intent.putExtra("Role", Role); // Pass the role to the next activity
            startActivity(intent);
        });
    }
}