package com.example.test;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHandler extends SQLiteOpenHelper {

    // Database constants
    private static final String DB_NAME = "Rhythem";
    private static final int DB_VERSION = 1;

    // Table and columns for user
    private static final String TABLE_USER = "user_tbl";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_FIRST_NAME = "firstName";
    private static final String COLUMN_LAST_NAME = "lastName";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_CONFIRM_EMAIL = "confirmEmail";

    // Table and columns for devices
    private static final String TABLE_DEVICES = "devices";
    private static final String COLUMN_DEVICE_ID = "deviceId";
    private static final String COLUMN_DEVICE_NAME = "deviceName";

    private static final String TABLE_Music = "Music";
    private static final String COLUMN_MID = "MuiscId";
    private static final String COLUMN_DATA = "data";

    private static final String COLUMN_TIME = "Time";
    private Context context;

    // Constructor
    public DBHandler(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create user table
        String CREATE_USER_TABLE = "CREATE TABLE " + TABLE_USER + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USERNAME + " TEXT UNIQUE, "
                + COLUMN_PASSWORD + " TEXT, "
                + COLUMN_FIRST_NAME + " TEXT, "
                + COLUMN_LAST_NAME + " TEXT, "
                + COLUMN_EMAIL + " TEXT, "
                + COLUMN_CONFIRM_EMAIL + " TEXT)";
        db.execSQL(CREATE_USER_TABLE);

        // Create devices table
        String CREATE_DEVICES_TABLE = "CREATE TABLE " + TABLE_DEVICES + " ("
                + COLUMN_DEVICE_ID + " TEXT PRIMARY KEY, "
                + COLUMN_DEVICE_NAME + " TEXT NOT NULL)";
        db.execSQL(CREATE_DEVICES_TABLE);


        //music table
        String CREATE_MUSIC_TABLE = "CREATE TABLE " + TABLE_Music + " ("
                + COLUMN_MID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_DATA + " TEXT NOT NULL ,"
                + COLUMN_TIME + " TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        db.execSQL(CREATE_MUSIC_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop old tables if they exist
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DEVICES);
        onCreate(db);
    }

    // Add a new user
    public boolean addUser(registartion current_reg) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        try {
            values.put(COLUMN_USERNAME, current_reg.Get_UserName());
            values.put(COLUMN_PASSWORD, current_reg.Get_Password());
            values.put(COLUMN_FIRST_NAME, current_reg.Get_FirstName());
            values.put(COLUMN_LAST_NAME, current_reg.Get_LastName());
            values.put(COLUMN_EMAIL, current_reg.Get_Email());
            values.put(COLUMN_CONFIRM_EMAIL, current_reg.Get_Confirmemail());

            long result = db.insert(TABLE_USER, null, values);
            return result != -1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            db.close();
        }
    }

    // Validate user login
    public boolean validateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_USER + " WHERE " + COLUMN_USERNAME + "=? AND " + COLUMN_PASSWORD + "=?";
        Cursor cursor = db.rawQuery(query, new String[]{username, password});
        boolean isValid = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return isValid;
    }

    // Add a new device
    public void addDevice(String deviceId, String deviceName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DEVICE_ID, deviceId);
        values.put(COLUMN_DEVICE_NAME, deviceName);
        db.insert(TABLE_DEVICES, null, values);
        db.close();
    }

    // Retrieve all devices
    public Cursor getDevices() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_DEVICES, null);
    }

    // Check user login and save login session
    public boolean check_login(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM user_tbl WHERE username=? AND password=?", new String[]{username, password});

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close(); // Close DB to avoid memory leaks
        return exists;
    }

    // Get currently logged-in user details
    public Cursor getLoggedInUser() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("loggedInUser", null);

        if (username == null) {
            return null;
        }

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE " + COLUMN_USERNAME + "=?", new String[]{username});
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cursor;
    }

    public registartion getUserDetails(String username) throws Exception {  // Make sure it's username, not userId
        Cursor cursor;
        SQLiteDatabase db = this.getReadableDatabase();
        try {
        cursor = db.rawQuery("SELECT * FROM user_tbl WHERE username = 'sai'",null);

            registartion reg = new registartion();
            while(cursor.moveToNext()) {
                reg.set_UserName(cursor.getString(1));
                reg.set_password(cursor.getString(2));
                reg.set_FirstName(cursor.getString(3));
                reg.set_lastName(cursor.getString(4));
                reg.set_Email(cursor.getString(5));
            }
            cursor.close();
            return reg;
        }catch (Exception ex)
        {
            throw ex;
        }


    }
    public void insertMusicData(String data) {
        SQLiteDatabase sq = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DATA, data);
    try{
        sq.insert(TABLE_Music, null, values);
        sq.close();
    } catch (SQLException e){
        throw e;
    }
    }
    





    public void clearLoginSession() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove("loggedInUser");
        editor.apply();
    }
}
