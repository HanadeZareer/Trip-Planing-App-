package com.example.assignment1;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class AddTrip extends AppCompatActivity {
    private DatePickerDialog datePickerDialog;
    private Button btnDatePicker, btnTimePicker;
    private EditText edtDest, edtID;
    private Boolean edit = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setContentView(R.layout.activity_add_trip);
        initDatePicker();
        btnDatePicker = findViewById(R.id.btnDatePicker);
        btnDatePicker.setText(getTodaysDate());
        btnTimePicker = findViewById(R.id.btnTimePicker);
        edtDest = findViewById(R.id.edtDest);
        edtID = findViewById(R.id.edtID);

        Intent intent = getIntent();
        if(intent != null){
            edit = intent.getBooleanExtra("edit", false);
            if(edit){
                edtDest.setText(intent.getStringExtra("dest"));
                edtID.setText(intent.getIntExtra("position", -1));
                long dateMillis = intent.getLongExtra("date", -1);
                btnTimePicker.setText(intent.getStringExtra("time"));

                if(dateMillis != -1){

                    Date date = new Date(dateMillis);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy", Locale.getDefault());
                    btnDatePicker.setText(simpleDateFormat.format(date));
                }
            }
        }



    }

    private String getTodaysDate() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        month = month +1;
        int day = cal.get(Calendar.DAY_OF_MONTH);
        return month+" " + day +" " +year;
    }

    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                month = month + 1;
                String date = month+"-" + day +"-" +year;
                btnDatePicker.setText(date);
            }
        };
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_LIGHT;
        datePickerDialog = new DatePickerDialog(this, R.style.DialogTheme, dateSetListener, year, month, day);
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
    }


    private void openDatePicker(View view) {
        datePickerDialog.show();
    }
    private void openTimePicker(View view) {
        TimePickerDialog  timePickerDialog = new TimePickerDialog(this, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker timePicker, int hours, int minutes) {
                btnTimePicker.setText(hours+":"+minutes);

            }
        }, 15, 00, true);
    }

    private void setOnInsertImg(View view) {
    }

    private void onSaveButton(View view){
        Intent data = new Intent();

        if(!edtID.getText().toString().trim().isEmpty() && !edtDest.getText().toString().trim().isEmpty()){
            data.putExtra("ID", Integer.parseInt(edtID.getText().toString().trim()));
            data.putExtra("dest", edtDest.getText().toString().trim());
            data.putExtra("date", btnDatePicker.getText().toString().trim());
            data.putExtra("time", btnTimePicker.getText().toString().trim());
            setResult(RESULT_OK,data);
            finish();
        }else Toast.makeText(AddTrip.this, "Please fill all fields", Toast.LENGTH_SHORT).show();

        if(edit){
            if(!edtID.getText().toString().trim().isEmpty() && !edtDest.getText().toString().trim().isEmpty()){

                data.putExtra("ID", edtID.getText().toString().trim());
                data.putExtra("dest", edtDest.getText().toString().trim());
                data.putExtra("date", btnDatePicker.getText());
                data.putExtra("time", btnTimePicker.getText().toString());
                edit = false;
                setResult(RESULT_OK,data);
                finish();
            }else Toast.makeText(AddTrip.this, "Please fill all fields", Toast.LENGTH_SHORT).show();

        }
    }


}