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
    public static final String ID = "userid";
    public static final String EMPLOYEEID = "employeeid";

    public UserDatabaseHelper(Context context) {
        super(context, "user.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable =
                "CREATE TABLE " + USERS + " (" + ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + USERNAME + " TEXT, " + PASSWORD + " TEXT, " + EMPLOYEEID + " INTEGER)";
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
                int employeeid = cursor.getInt(3);
                User dataModel = new User(id, username, password, employeeid);
                outputList.add(dataModel);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return outputList;

    }
}