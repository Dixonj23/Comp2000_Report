package com.example.comp2000cw1;

import android.os.Bundle;
import android.widget.Button;

import com.example.comp2000cw1.notifications.NotificationHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

import androidx.appcompat.widget.Toolbar;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;

import com.example.comp2000cw1.databinding.ActivityHomescreenBinding;

import java.util.Objects;

public class HomescreenActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private Toolbar toolbar;
    public String Role = LoginActivity.Role;
    Button summaryButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        com.example.comp2000cw1.databinding.ActivityHomescreenBinding binding = ActivityHomescreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        summaryButton = findViewById(R.id.summaryButton);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        // Create notification channel
        NotificationHelper.createNotificationChannel(this);

        /*TODO

        Create SQLite database for notifications

        Access and display notifications in card view on home screen



        */



        // Sidebar setup
        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        // Sidebar Navigation
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_homescreen);

        appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_profile, R.id.nav_settings)
                .setOpenableLayout(drawerLayout)
                .build();

        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        // Setup Navigation Drawer
        NavigationView navigationView = findViewById(R.id.nav_view);
        NavigationUI.setupWithNavController(navigationView, navController);
        android.view.Menu menu = navigationView.getMenu();

        // Setup Bottom Navigation
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        NavigationUI.setupWithNavController(bottomNavigationView, navController);

        // Holiday summary button
        summaryButton.setOnClickListener(view -> navController.navigate(R.id.nav_holidays));


        // Display Admin only options
        menu.findItem(R.id.nav_leave).setVisible(Objects.equals(Role, "admin"));
        menu.findItem(R.id.nav_manage).setVisible(Objects.equals(Role, "admin"));

    }




    public void setToolbarTitle(String title) {
        toolbar.setTitle(title);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_homescreen);
        return NavigationUI.navigateUp(navController, appBarConfiguration) || super.onSupportNavigateUp();
    }
}
