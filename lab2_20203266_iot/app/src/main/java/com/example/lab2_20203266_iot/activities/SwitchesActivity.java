package com.example.lab2_20203266_iot.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.adapters.SwitchAdapter;
import com.example.lab2_20203266_iot.models.Switch;
import com.example.lab2_20203266_iot.utils.DataManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class SwitchesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SwitchAdapter adapter;
    private TextView txtNoData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_switches);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Switches");

        recyclerView = findViewById(R.id.recyclerSwitches);
        txtNoData = findViewById(R.id.txtNoData);
        FloatingActionButton fab = findViewById(R.id.fabAddSwitch);

        fab.setOnClickListener(v -> {
            Intent i = new Intent(SwitchesActivity.this, NuevoSwitchActivity.class);
            startActivity(i);
        });

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        List<Switch> switches = DataManager.getInstance().getSwitches();
        if (switches.isEmpty()) {
            txtNoData.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            txtNoData.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new SwitchAdapter(switches, position -> {
                Intent i = new Intent(SwitchesActivity.this, EditarSwitchActivity.class);
                i.putExtra("index", position);
                startActivity(i);
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
