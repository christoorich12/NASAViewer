package com.example.nasaviewer;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Helper class for managing the SQLite database for favourite NASA items.
 */
public class NASADatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "nasa_db";
    public static final int VERSION = 1;
    public static final String TABLE_NAME = "favourites";
    public static final String COL_ID = "_id";
    public static final String COL_TITLE = "title";
    public static final String COL_DATE = "date";
    public static final String COL_EXPLANATION = "explanation";
    public static final String COL_URL = "url";
    public static final String COL_HDURL = "hdurl";

    /**
     * Constructor.
     * @param context The application context.
     */
    public NASADatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TITLE + " TEXT, " +
                COL_DATE + " TEXT, " +
                COL_EXPLANATION + " TEXT, " +
                COL_URL + " TEXT, " +
                COL_HDURL + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    /**
     * Inserts a new favourite item.
     * @param values The values to insert.
     * @return The ID of the newly inserted row.
     */
    public long insertFavourite(ContentValues values) {
        return getWritableDatabase().insert(TABLE_NAME, null, values);
    }

    /**
     * Retrieves all favourites.
     * @return A Cursor containing all favourite items.
     */
    public Cursor getAllFavourites() {
        return getReadableDatabase().query(TABLE_NAME, null, null, null, null, null, COL_DATE + " DESC");
    }

    /**
     * Deletes a favourite item.
     * @param id The ID of the item to delete.
     * @return The number of rows affected.
     */
    public int deleteFavourite(long id) {
        return getWritableDatabase().delete(TABLE_NAME, COL_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
