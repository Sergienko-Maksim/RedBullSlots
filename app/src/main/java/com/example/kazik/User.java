package com.example.kazik;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_table")
public class User {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name="id")
    private int id;
    @ColumnInfo(name = "balik")
    private long balik;
    @ColumnInfo(name = "name")
    private String name;

    public User(int id, long balik, String name) {
        this.id = id;
        this.balik = balik;
        this.name = name;
    }

    public long getBalik() {
        return balik;
    }

    public void setBalik(long balik) {
        this.balik = balik;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
