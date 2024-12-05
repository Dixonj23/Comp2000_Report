package com.example.comp2000cw1.notifications;
import static com.example.comp2000cw1.LoginActivity.foundUser;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import androidx.core.app.NotificationCompat;

import com.example.comp2000cw1.HomescreenActivity;
import com.example.comp2000cw1.users.User;
import com.example.comp2000cw1.users.UserDatabaseHelper;

public class NotificationHelper {

    private static final String CHANNEL_ID = "my_channel_id";
    private static final int NOTIFICATION_ID = 1;
    private static Boolean NotificationsState = true;
    public static Context context;

    //Method to enable/disable notifications
    public static void ToggleNotifications(Context context) {
        if (foundUser.getNotifications() == 1){
            Log.d("SwitchState", "Notifications Off");


            User updated = new User(
                    foundUser.getUsername(),
                    foundUser.getPassword(),
                    foundUser.getRole(),
                    0,
                    foundUser.getEmployeeID()

            );


            //update user notifications preference
            try (UserDatabaseHelper databaseHelper = new UserDatabaseHelper(context)) {
                boolean success = databaseHelper.updateUser(updated);
                if (success) {
                    Toast.makeText(context,
                            "user updated", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context,
                            "user not updated", Toast.LENGTH_SHORT).show();
                }
            }

        }
        else{
            Log.d("SwitchState", "Notifications On");
            //update user notifications preference
            User updated = new User(
                    foundUser.getUsername(),
                    foundUser.getPassword(),
                    foundUser.getRole(),
                    1,
                    foundUser.getEmployeeID()

            );


            //update user notifications preference
            try (UserDatabaseHelper databaseHelper = new UserDatabaseHelper(context)) {
                boolean success = databaseHelper.updateUser(updated);
                if (success) {
                    Toast.makeText(context,
                            "user updated", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context,
                            "user not updated", Toast.LENGTH_SHORT).show();
                }
            }

        }
    }


    // Method to create notification channel
    public static void createNotificationChannel(Context context) {
        String channelName = "Example Channel";
        String channelDescription = "This channel is for example notifications.";
        int importance = NotificationManager.IMPORTANCE_DEFAULT;

        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, channelName, importance);
        channel.setDescription(channelDescription);

        NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(channel);
    }

    // Method to show a notification
    public static void showNotification(Context context, String title, String content) {

        // Create an Intent to launch the MainActivity when notification is tapped
        Intent intent = new Intent(context, HomescreenActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        // Build the notification with dynamic content
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info) // Use app icon
                .setContentTitle(title) // Use dynamic title
                .setContentText(content) // Use dynamic content
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true); // Dismiss the notification when tapped

        // Show the notification
        if (foundUser == null || foundUser.getNotifications() == 1){
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            notificationManager.notify(NOTIFICATION_ID, builder.build());
        }
        else {
            Log.d("NotificationState", "Notifications are disabled");
        }

    }
}