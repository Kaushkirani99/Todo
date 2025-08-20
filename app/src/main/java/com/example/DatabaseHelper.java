package com.example.TodoAppModel.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.TodoAppModel.Model.TodoAppModel;

import java.util.ArrayList;
import java.util.List;



    public class DatabaseHelper extends SQLiteOpenHelper {

        private static final String DATABASE_NAME = "TODO_DATABASE";
        private static final int DATABASE_VERSION = 1;
        private static final String TABLE_NAME = "TODO_TABLE";
        private static final String COL_1 = "ID";
        private static final String COL_2 = "TASK";
        private static final String COL_3 = "STATUS";

        public DatabaseHelper(Context context) {
            super(context, DATABASE_NAME, null, 1);
        }

        @Override
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            sqLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "(ID INTEGER PRIMARY KEY " +
                    "AUTOINCREMENT,TASK TEXT,STATUS INTEGER)");

        }

        @Override
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
            sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
            onCreate(sqLiteDatabase);

        }

        public void insertTask(TodoAppModel model) {

            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_2, model.getTask());
            contentValues.put(COL_3, 0);

            db.insert(TABLE_NAME, null, contentValues);

        }

        public void updateTask(int id, String task) {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_2, task);
            db.update(TABLE_NAME, contentValues, "ID=?", new String[]{String.valueOf(id)});

        }

        public void updateStatus(int id, int status) {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_3, status);
            db.update(TABLE_NAME, contentValues, "ID=?", new String[]{String.valueOf(id)});
        }

        public void deleteTask(int id) {
            SQLiteDatabase db = this.getWritableDatabase();
            db.delete(TABLE_NAME, "ID=?", new String[]{String.valueOf(id)});

        }

        public List<TodoAppModel> getAllTasks() {
            SQLiteDatabase db = this.getReadableDatabase();
            Cursor cursor = null;
            List<TodoAppModel> modelList = new ArrayList<>();

            db.beginTransaction();
            try {
                cursor = db.query(TABLE_NAME, null, null, null, null, null
                        , null);
                if (cursor != null) {
                    if (cursor.moveToFirst()) do {
                        TodoAppModel todo_appModel = new TodoAppModel();
                        todo_appModel.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_1)));
                        todo_appModel.setTask(cursor.getString(cursor.getColumnIndexOrThrow(COL_2)));
                        todo_appModel.setStatus(cursor.getInt(cursor.getColumnIndexOrThrow(COL_3)));
                        modelList.add(todo_appModel);

                    } while (cursor.moveToNext());
                }
            } finally {
                db.endTransaction();
                if (cursor != null) {
                    cursor.close();
                }

            }
            return modelList;
        }
    }


