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
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.notifications.NotificationHelper;
import com.example.comp2000cw1.services.EmployeeService;
import com.example.comp2000cw1.users.User;
import com.example.comp2000cw1.users.UserDatabaseHelper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;


public class LoginActivity extends AppCompatActivity {
    EditText username;
    EditText password;
    Button loginButton;
    static String Role;
    public static User foundUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check for notification permission on Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }


        UserDatabaseHelper databaseHelper = new UserDatabaseHelper(this);
        List<User> data = databaseHelper.getAllUsers();
        Log.d("SQLdata", data.toString());



        setContentView(R.layout.activity_login);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);
        loginButton.setOnClickListener(view -> {
            String enteredUsername = username.getText().toString();
            String enteredPassword = password.getText().toString();


            foundUser = databaseHelper.getUserByUsername(enteredUsername);

            if (foundUser != null) {
                Log.d("Test", "Employee id = " + foundUser.getEmployeeID());

                System.out.println("Username: " + foundUser.getUsername());
                if (enteredPassword.equals(foundUser.getPassword()) && Objects.equals(foundUser.getRole(), "Admin")) {
                    Role = "admin";
                    NotificationHelper.showNotification(LoginActivity.this, "Admin Login", "Success");
                    Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                }else if (enteredPassword.equals(foundUser.getPassword()) && Objects.equals(foundUser.getRole(), "User")) {
                    Role = "user";
                    NotificationHelper.showNotification(LoginActivity.this, "User Login", "Success");
                    Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                }else {
                    NotificationHelper.showNotification(LoginActivity.this, "Failed Login Attempt", "Please try again");
                    Toast.makeText(LoginActivity.this, "Login Failed!", Toast.LENGTH_SHORT).show();
                    return; // Exit the method if login fails
                    }

            } else {
                //Safety default admin account
                if (enteredUsername.equals("admin") && enteredPassword.equals("1234")){
                    Role = "admin";
                    NotificationHelper.showNotification(LoginActivity.this, "Admin Login", "Success");
                    Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                } else{
                    System.out.println("User not found.");
                }
            }

            //Auto increment salary
           /* EmployeeService.getEmployeeById(this, foundUser.getEmployeeID(), new EmployeeService.EmployeeCallback() {
                @Override
                public void onSuccess(List<Employee> employees) {}
                @Override
                public void onSuccess(Employee employee) {
                    String date1 = employee.getJoiningdate();

                    LocalDate currentDate = LocalDate.now();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    String date2 = currentDate.format(formatter);

                    // Parse the strings into LocalDate objects
                    LocalDate startDate = LocalDate.parse(date1, formatter);
                    LocalDate endDate = LocalDate.parse(date2, formatter);

                    // Calculate the number of years between the dates
                    long yearsBetween = ChronoUnit.YEARS.between(startDate, endDate);


                    double currentSalary = employee.getSalary(); //Starting salary
                    double annualIncreaseRate = 0.05; // 5% increase per year
                    int years = (int) yearsBetween;
                    // Calculate the increased salary

                    double newSalary = currentSalary * Math.pow((1 + annualIncreaseRate), years);
                    Employee salary = new Employee();
                    salary.setFirstname(employee.getFirstname());
                    salary.setLastname(employee.getLastname());
                    salary.setDepartment(employee.getDepartment());
                    salary.setEmail(employee.getEmail());
                    salary.setJoiningdate(employee.getJoiningdate());
                    salary.setSalary((float) newSalary);
                    EmployeeService.updateEmployee(LoginActivity.this, employee.getId(), salary);
                }
                @Override
                public void onSuccess(String message) {}
                @Override
                public void onError(String errorMessage) {}
                @Override
                public void onError(Exception error) {}
            });

            */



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