package com.example.comp2000cw1.users;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class UserDatabaseHelper extends SQLiteOpenHelper {

    public static final String USERS = "users";
    public static final String USERNAME = "username";
    public static final String PASSWORD = "password";
    public static final String ROLE = "role";
    public static final String ID = "userid";
    public static final String EMPLOYEEID = "employeeid";

    public UserDatabaseHelper(Context context) {
        super(context, "user.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable =
                "CREATE TABLE " + USERS + " (" + ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + USERNAME + " TEXT, " + PASSWORD + " TEXT, " + ROLE + " TEXT, " + EMPLOYEEID + " INTEGER)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String dropTable = "DROP TABLE IF EXISTS " + USERS;
        db.execSQL(dropTable);
        onCreate(db);
    }

    public boolean adduser(User dataModel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(USERNAME, dataModel.getUsername());
        cv.put(PASSWORD, dataModel.getPassword());
        cv.put(ROLE, dataModel.getRole());
        cv.put(EMPLOYEEID, dataModel.getEmployeeID());

        long result = db.insert(USERS, null, cv);
        return result != -1;
    }

    public List<User> getAllUsers() {
        List<User> outputList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + USERS;
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String username = cursor.getString(1);
                String password = cursor.getString(2);
                String role = cursor.getString(3);
                int employeeid = cursor.getInt(4);
                User dataModel = new User(username, password, role, employeeid);
                outputList.add(dataModel);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return outputList;

    }

    public User getUserByUsername(String username) {
        User user = null;
        SQLiteDatabase db = this.getReadableDatabase();

        // Query to select a user by username
        String query = "SELECT * FROM " + USERS + " WHERE username = ?";
        Cursor cursor = db.rawQuery(query, new String[]{username});

        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            String userName = cursor.getString(1);
            String password = cursor.getString(2);
            String role = cursor.getString(3);
            int employeeId = cursor.getInt(4);
            user = new User(userName, password, role, employeeId);
        }

        // Close cursor and database
        cursor.close();
        db.close();

        return user;
    }

    public User getUserByEmployeeId(int EmployeeID) {
        User user = null;
        SQLiteDatabase db = this.getReadableDatabase();

        // Query to select a user by username
        String query = "SELECT * FROM " + USERS + " WHERE employeeid = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(EmployeeID)});

        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            String userName = cursor.getString(1);
            String password = cursor.getString(2);
            String role = cursor.getString(3);
            int employeeId = cursor.getInt(4);
            user = new User(userName, password, role, employeeId);
        }

        // Close cursor and database
        cursor.close();
        db.close();

        return user;
    }

    public boolean deleteUser(String username){
        SQLiteDatabase db = this.getWritableDatabase();
        String query = "DELETE FROM " + USERS + " WHERE " + USERNAME + " = '" + username + "'";
        Cursor cursor = db.rawQuery(query, null);
        return !cursor.moveToFirst();
    }
}