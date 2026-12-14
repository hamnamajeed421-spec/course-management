package com.example.assignment2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/** SQLite data source (internal storage) for the Courses module. */
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "courses.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE = "courses";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_TEACHER = "teacher";
    private static final String COL_CREDITS = "credits";

    public DatabaseHelper(Context context) {
        super(context.getApplicationContext(), DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT NOT NULL, "
                + COL_TEACHER + " TEXT NOT NULL, "
                + COL_CREDITS + " INTEGER NOT NULL)");

        // Sample data inserted the first time the database is created
        insertSeed(db, "Mobile Application Development", "Mr. Ahmed Khan", 3);
        insertSeed(db, "Database Systems", "Dr. Sara Ali", 3);
        insertSeed(db, "Operating Systems", "Dr. Usman Tariq", 3);
        insertSeed(db, "Computer Networks", "Ms. Ayesha Noor", 3);
        insertSeed(db, "Software Engineering", "Mr. Bilal Hussain", 2);
    }

    private void insertSeed(SQLiteDatabase db, String name, String teacher, int credits) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TEACHER, teacher);
        values.put(COL_CREDITS, credits);
        db.insert(TABLE, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long addCourse(Course course) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, course.getName());
        values.put(COL_TEACHER, course.getTeacher());
        values.put(COL_CREDITS, course.getCredits());
        return getWritableDatabase().insert(TABLE, null, values);
    }

    public int updateCourse(Course course) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, course.getName());
        values.put(COL_TEACHER, course.getTeacher());
        values.put(COL_CREDITS, course.getCredits());
        return getWritableDatabase().update(TABLE, values, COL_ID + "=?",
                new String[]{String.valueOf(course.getId())});
    }

    public int deleteCourse(int id) {
        return getWritableDatabase().delete(TABLE, COL_ID + "=?",
                new String[]{String.valueOf(id)});
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        Cursor cursor = getReadableDatabase().query(TABLE, null, null, null,
                null, null, COL_ID + " DESC");
        try {
            while (cursor.moveToNext()) {
                list.add(new Course(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TEACHER)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_CREDITS))));
            }
        } finally {
            cursor.close();
        }
        return list;
    }
}
