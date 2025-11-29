package com.example.assignment1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

import com.google.gson.Gson;

public class MainActivity extends AppCompatActivity {
    SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
    SharedPreferences.Editor editor = prefs.edit();
    private TripAdapter adapter;
    private ArrayList<Trip> trips;
    public static final String DATA = "DATA";

    private Gson json = new Gson();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recycler = findViewById(R.id.recyclerView);
       trips = new ArrayList<>(Arrays.asList(Trip.trips));


       String data = prefs.getString(DATA, "");
       if(!data.equals("")){
           Trip[] trip = json.fromJson(data, Trip[].class);
           for(int i = 0; i< trip.length; i++){
               trips.add(trip[i]);
           }
       }

        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TripAdapter(trips);
        recycler.setAdapter(adapter);
    }

    protected void OnPause(){
        super.onPause();
        String str = json.toJson(trips);
        editor.putString(DATA, str);
        editor.commit();


    }
    private void setOnSearchButton(View view) {
        String data = json.toJson(trips);
        Intent intent = new Intent(MainActivity.this, Search.class);
        intent.putExtra(DATA, data);
        startActivity(intent);

    }

    private void onAddButton(View view){
        Intent intent = new Intent(MainActivity.this, AddTrip.class);
        startActivityForResult(intent, 100);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data){

        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode == RESULT_OK && data != null){

                SimpleDateFormat simpleDateFormat  = new SimpleDateFormat("MM-dd-yyyy", Locale.getDefault());
                Date date = null;
                try {
                    date = simpleDateFormat.parse(data.getStringExtra("date"));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }

            if(requestCode == 100){
                Trip newTrip = new Trip(trips.size(), data.getStringExtra("dest"), date, data.getStringExtra("time"), 0);
                trips.add(newTrip);
            }



            if(requestCode == 200){
                int pos = Integer.parseInt(data.getStringExtra("ID"));
                trips.set(pos, new Trip(pos, data.getStringExtra("dest"), date, data.getStringExtra("time"), 0));
            }
                adapter.notifyDataSetChanged();
        }
    }


}