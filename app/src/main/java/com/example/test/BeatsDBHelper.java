package com.example.test;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class BeatsDBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "beats.db";
    private static final int DATABASE_VERSION = 2; // Incremented version
    public static final String TABLE_BEATS = "beats";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_DATA_MODE = "data_model";
    public static final String COLUMN_AUDIO_DATA = "audio_data";
    public static final String COLUMN_TIMESTAMP = "timestamp"; // Added for sorting

    public static class BeatsData {
        private int dataMode;
        private int audioData;
        private long timestamp;

        public BeatsData(int dataMode, int audioData) {
            this.dataMode = dataMode;
            this.audioData = audioData;
            this.timestamp = System.currentTimeMillis();
        }

        public int getDataMode() { return dataMode; }
        public int getAudioData() { return audioData; }
        public long getTimestamp() { return timestamp; }
    }

    public BeatsDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_BEATS_TABLE = "CREATE TABLE " + TABLE_BEATS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_DATA_MODE + " INTEGER,"
                + COLUMN_AUDIO_DATA + " INTEGER,"
                + COLUMN_TIMESTAMP + " INTEGER)";
        db.execSQL(CREATE_BEATS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_BEATS + " ADD COLUMN " + COLUMN_TIMESTAMP + " INTEGER DEFAULT 0");
        }
    }

    public void storeData(int dataMode, int audioData) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DATA_MODE, dataMode);
        values.put(COLUMN_AUDIO_DATA, audioData);
        values.put(COLUMN_TIMESTAMP, System.currentTimeMillis());
        db.insert(TABLE_BEATS, null, values);
        db.close();
    }

    public void addBeatsList(ArrayList<BeatsData> beatList) {
        if (beatList == null || beatList.isEmpty()) return;

        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            for (BeatsData beat : beatList) {
                ContentValues values = new ContentValues();
                values.put(COLUMN_DATA_MODE, beat.getDataMode());
                values.put(COLUMN_AUDIO_DATA, beat.getAudioData());
                values.put(COLUMN_TIMESTAMP, beat.getTimestamp());
                db.insert(TABLE_BEATS, null, values);
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public void clearAllBeats() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BEATS, null, null);
        db.close();
    }

    public ArrayList<BeatsData> getAllBeatsData() {
        ArrayList<BeatsData> beatsDataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BEATS,
                new String[]{COLUMN_DATA_MODE, COLUMN_AUDIO_DATA, COLUMN_TIMESTAMP},
                null, null, null, null, COLUMN_TIMESTAMP + " DESC"); // Newest first

        if (cursor.moveToFirst()) {
            do {
                int dataMode = cursor.getInt(0);
                int audioData = cursor.getInt(1);
                BeatsData beat = new BeatsData(dataMode, audioData);
                beat.timestamp = cursor.getLong(2);
                beatsDataList.add(beat);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return beatsDataList;
    }
}