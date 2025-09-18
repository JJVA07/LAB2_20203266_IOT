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
import com.example.lab2_20203266_iot.adapters.RouterAdapter;
import com.example.lab2_20203266_iot.models.Router;
import com.example.lab2_20203266_iot.utils.DataManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class RoutersActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RouterAdapter adapter;
    private TextView txtNoData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_routers);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = findViewById(R.id.recyclerRouters);
        txtNoData = findViewById(R.id.txtNoData);
        FloatingActionButton fab = findViewById(R.id.fabAddRouter);

        fab.setOnClickListener(v -> {
            Intent i = new Intent(RoutersActivity.this, NuevoRouterActivity.class);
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
        List<Router> routers = DataManager.getInstance().getRouters();
        if (routers.isEmpty()) {
            txtNoData.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            txtNoData.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new RouterAdapter(routers, position -> {
                Intent i = new Intent(RoutersActivity.this, EditarRouterActivity.class);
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
