package com.example.sqlitedb_5a_fall25;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;

import java.util.ArrayList;

public class StudentDB {
    Context context;

    // variables for database and table
    private final String DATABASE_NAME = "studentdb";
    private final String TABLE_NAME = "student";
    private final String KEY_ID = "id";
    private final String KEY_NAME = "name";
    private final String KEY_FEES = "fees";

    private final int DATABASE_VERSION = 1;

    private StudentOpenHelper helper;
    private SQLiteDatabase sqLiteDatabase_write;
    private SQLiteDatabase sqLiteDatabase_read;


    public StudentDB(Context context)
    {
        this.context = context;
    }

    public void open()
    {
        helper = new StudentOpenHelper(context);
        sqLiteDatabase_write = helper.getWritableDatabase();
        sqLiteDatabase_read = helper.getReadableDatabase();
    }

    public long createStudent(String name, int fee)
    {
        ContentValues cv = new ContentValues();
        cv.put(KEY_NAME, name);
        cv.put(KEY_FEES, fee);

        return sqLiteDatabase_write.insert(TABLE_NAME, null, cv);
    }

    public ArrayList<Student> readAllStudent()
    {
        ArrayList<Student> students = new ArrayList<>();
        Cursor cursor = sqLiteDatabase_read.rawQuery("SELECT * FROM "+TABLE_NAME, null);

        int id_index = cursor.getColumnIndex(KEY_ID);
        int name_index = cursor.getColumnIndex(KEY_NAME);
        int fees_index = cursor.getColumnIndex(KEY_FEES);

        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext())
        {
            Student s = new Student();
            s.setId(cursor.getInt(id_index));
            s.setName(cursor.getString(name_index));
            s.setFees(cursor.getInt(fees_index));

            students.add(s);
        }

        cursor.close();

        return students;
    }

    public int updateStudent(int id, String newName, int newFees)
    {
        ContentValues cv = new ContentValues();
        cv.put(KEY_NAME, newName);
        cv.put(KEY_FEES, newFees);

        return sqLiteDatabase_write.update(TABLE_NAME, cv, KEY_ID+"=?", new String[]{String.valueOf(id)});
    }

    public int deleteStudent(int id)
    {
        return sqLiteDatabase_write.delete(TABLE_NAME, KEY_ID+"=?", new String[]{String.valueOf(id)});
    }

    public void close()
    {
        sqLiteDatabase_read.close();
        sqLiteDatabase_write.close();
        helper.close();
    }




    private class StudentOpenHelper extends SQLiteOpenHelper{

        public StudentOpenHelper(Context context)
        {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            String query = "CREATE TABLE "+TABLE_NAME+
                    "("+KEY_ID+" INTEGER PRIMARY KEY AUTOINCREMENT, "+
                    KEY_NAME+" TEXT,"+KEY_FEES+" INTEGER);";
            db.execSQL(query);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            String query = "DROP TABLE IF EXISTS "+TABLE_NAME;
            db.execSQL(query);
            onCreate(db);
        }
    }
}
