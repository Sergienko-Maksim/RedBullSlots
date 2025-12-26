package com.example.kazik;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {User.class}, version = UserDataBase.DATABASE_VERSION)
public abstract class UserDataBase extends RoomDatabase {
    public abstract UserDao userDao();
    private static final String DATABASE_NAME = "user_database.db";
    public static final int DATABASE_VERSION = 2;
    private static UserDataBase instance = null;
    public static UserDataBase newInstance(Context context){
        if(instance==null){

            instance= Room.databaseBuilder(context,
                            UserDataBase.class,
                            DATABASE_NAME)
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}
