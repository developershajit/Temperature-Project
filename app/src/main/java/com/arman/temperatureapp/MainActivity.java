package com.arman.temperatureapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

EditText edCelsius, edFahrenheit;
TextView tvfahren, tvCel;
Button buttonFahern, buttoncel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edCelsius = findViewById(R.id.edCelsius);
        edFahrenheit = findViewById(R.id.edFahrenheit);
        tvfahren = findViewById(R.id.tvfahren);
        tvCel = findViewById(R.id.tvCel);
        buttonFahern = findViewById(R.id.buttonFahern);
        buttoncel = findViewById(R.id.buttoncel);


      // <<<<<<<<<<<<<<<<<< Celsius to Fahrenheit Convert Start>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

        buttonFahern.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String sCelsius = edCelsius.getText().toString();

                if(sCelsius.length()>0) {

                    Float Celsius, Fahrenheit;

                    Celsius = Float.parseFloat(sCelsius);
                    Fahrenheit = (float) (Celsius * 1.8 + 32);

                    tvfahren.setText(Fahrenheit+"°F");

                 }
                else {
                    edCelsius.setError("Please inter the Celsius Number");
                    tvfahren.setText("Result Fault");
                    Toast.makeText(MainActivity.this,"Please inter the Celsius Number",Toast.LENGTH_SHORT).show();

                }


            }
        });
     //<<<<<<<<<<<<<<<<<<<<< Celsius to Fahrenheit Convert End >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

        //============================= Fahenheit to Celsius Convert Start ====================================


        buttoncel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

             String sFahrenheit = edFahrenheit.getText().toString();

             if (sFahrenheit.length()>0) {

                 Float Fahrenheit, Celsius;

                 Fahrenheit = Float.parseFloat(sFahrenheit);

                 Celsius = (float) ((Fahrenheit-32) / 1.8);
                 String point = String.format("%.2f",Celsius);
                 tvCel.setText(point+"°C");

             }

             else {
                 edFahrenheit.setError("Please inter the Fahrenheit Number");
                 tvCel.setText("Result Fault");
                 Toast.makeText(MainActivity.this,"Please inter the Fahrenheit Number",Toast.LENGTH_SHORT).show();

             }


            }
        });





    }
}