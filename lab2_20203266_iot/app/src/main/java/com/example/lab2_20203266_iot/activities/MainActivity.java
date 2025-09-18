package com.example.lab2_20203266_iot.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.lab2_20203266_iot.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("AppIOT - Lab 2");

        // Botones existentes
        Button btnRouters = findViewById(R.id.btnRouters);
        Button btnReporte = findViewById(R.id.btnReporte);

        // Nuevos botones
        Button btnSwitches = findViewById(R.id.btnSwitches);
        Button btnAccessPoints = findViewById(R.id.btnAccessPoints);

        btnRouters.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, RoutersActivity.class);
            startActivity(i);
        });

        btnReporte.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ReporteActivity.class);
            startActivity(i);
        });

        btnSwitches.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, SwitchesActivity.class);
            startActivity(i);
        });

        btnAccessPoints.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AccessPointsActivity.class);
            startActivity(i);
        });
    }
}
