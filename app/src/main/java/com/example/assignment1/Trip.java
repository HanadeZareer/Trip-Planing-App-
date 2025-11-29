package com.example.assignment1;

import java.util.Date;

public class Trip {
    private int Id;
    private String dest;
    private Date date;
    private String time;
    private int img;

    public final static Trip[] trips = {
        new Trip(0, "Dolomites Italy", new Date(2026, 2, 23), "1:00", R.drawable.dolomites_italy),
            new Trip(1, "Great Wall of China", new Date(2026, 5, 1), "5:00", R.drawable.great_wall_of_china),
            new Trip(2, "Petra in Jordan", new Date(2026, 6, 20), "2:00", R.drawable.petra_in_jordan),
            new Trip(3, "Pyramids of Egypt", new Date(2026, 10, 18), "9:00", R.drawable.pyramids_of_egypt),
            new Trip(4, "Greece", new Date(2026, 1, 10), "6:00", R.drawable.greece),

    };

    public Trip(int id, String dest, Date date, String time, int img) {
        Id = id;
        this.dest = dest;
        this.date = date;
        this.time = time;
        this.img = img;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getDest() {
        return dest;
    }

    public void setDest(String dest) {
        this.dest = dest;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }
}
