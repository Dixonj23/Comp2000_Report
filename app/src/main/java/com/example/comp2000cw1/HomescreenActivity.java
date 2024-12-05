package com.example.comp2000cw1;

import android.os.Bundle;
import android.view.Menu;
import android.widget.TextView;

import com.example.comp2000cw1.databinding.ActivityHomescreenBinding;
import com.example.comp2000cw1.notifications.NotificationHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

import androidx.appcompat.widget.Toolbar;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Objects;

public class HomescreenActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private Toolbar toolbar;
    public String Role = LoginActivity.Role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityHomescreenBinding binding = ActivityHomescreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        // Create notification channel
        NotificationHelper.createNotificationChannel(this);

        // Sidebar Layout
        DrawerLayout drawerLayout = binding.drawerLayout;
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);



        appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_profile, R.id.nav_settings)
                .setOpenableLayout(drawerLayout)
                .build();



        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_content_homescreen);

        if (navHostFragment != null) {

            NavController navController = navHostFragment.getNavController();

            // Setup NavigationUI here
            NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

            // Setup Navigation Drawer
            NavigationView navigationView = binding.navView;
            NavigationUI.setupWithNavController(navigationView, navController);
            Menu menu = navigationView.getMenu();

            menu.findItem(R.id.nav_leave).setVisible(Objects.equals(Role, "admin"));
            menu.findItem(R.id.nav_manage).setVisible(Objects.equals(Role, "admin"));

            // Setup Bottom Navigation
            BottomNavigationView bottomNavigationView = binding.bottomNavigation;
            NavigationUI.setupWithNavController(bottomNavigationView, navController);

        }

        TextView username = findViewById(R.id.username);
        if (LoginActivity.foundUser != null){
            username.setText(LoginActivity.foundUser.getUsername());
        }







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
