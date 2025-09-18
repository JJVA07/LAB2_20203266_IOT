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
import com.example.lab2_20203266_iot.adapters.AccessPointAdapter;
import com.example.lab2_20203266_iot.models.AccessPoint;
import com.example.lab2_20203266_iot.utils.DataManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class AccessPointsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AccessPointAdapter adapter;
    private TextView txtNoData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_access_points);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Access Points");
        }

        recyclerView = findViewById(R.id.recyclerAccessPoints);
        txtNoData = findViewById(R.id.txtNoData);
        FloatingActionButton fab = findViewById(R.id.fabAddAccessPoint);

        fab.setOnClickListener(v -> {
            Intent i = new Intent(AccessPointsActivity.this, NuevoAccessPointActivity.class);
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
        List<AccessPoint> accessPoints = DataManager.getInstance().getAccessPoints();
        if (accessPoints.isEmpty()) {
            txtNoData.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            txtNoData.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new AccessPointAdapter(accessPoints, position -> {
                Intent i = new Intent(AccessPointsActivity.this, EditarAccessPointActivity.class);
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
