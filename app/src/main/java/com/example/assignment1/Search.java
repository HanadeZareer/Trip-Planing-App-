package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Search extends AppCompatActivity {
    private ImageView imageView;
    private TextView tvDest, tvTime, tvDate;
    private CardView cardView;
    private EditText edtSearch;
    Gson gson = new Gson();
    private Boolean found = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setUpViews();
        edtSearch.setOnKeyListener((view, keyCode, event) -> {
            if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN){
                Intent intent = getIntent();
                String data = intent.getStringExtra("DATA");
                Trip[] trips = gson.fromJson(data, Trip[].class);
                String destination = edtSearch.getText().toString().trim();

                for(int i =0; i < trips.length; i++){
                    if(trips[i].getDest().contains(destination)){
                        found = true;
                        cardView.setVisibility(View.VISIBLE);
                        tvDest.setText(trips[i].getDest());
                        Date date = trips[i].getDate();
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy", Locale.getDefault());
                        tvDate.setText(simpleDateFormat.format(date));
                        tvTime.setText(trips[i].getTime());
                        imageView.setImageResource(trips[i].getImg());

                    }
                }
                if(!found){
                    cardView.setVisibility(View.GONE);
                    Toast.makeText(this, "trip doesn't exist", Toast.LENGTH_SHORT).show();
                }
                return true;
            }return false;
        });


    }

    private void setUpViews() {
        cardView = findViewById(R.id.cardView);
        edtSearch = findViewById(R.id.edtSearch);
        imageView = findViewById(R.id.imageView);
        tvDest = findViewById(R.id.tvDest);
        tvTime = findViewById(R.id.tvTime);
        tvDate = findViewById(R.id.tvDate);
    }


}