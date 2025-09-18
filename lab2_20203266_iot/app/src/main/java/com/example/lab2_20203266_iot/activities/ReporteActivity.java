package com.example.lab2_20203266_iot.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.adapters.ReporteAdapter;
import com.example.lab2_20203266_iot.models.AccessPoint;
import com.example.lab2_20203266_iot.models.Router;
import com.example.lab2_20203266_iot.models.Switch;
import com.example.lab2_20203266_iot.utils.DataManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReporteActivity extends AppCompatActivity {

    private RecyclerView recyclerReporte;
    private ReporteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reporte);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Reportes");
        }

        recyclerReporte = findViewById(R.id.recyclerReporte);

        loadData();
    }

    private void loadData() {
        // Inicializamos agrupación por estado
        Map<String, List<String>> agrupados = new HashMap<>();
        agrupados.put("Operativo", new ArrayList<>());
        agrupados.put("En reparación", new ArrayList<>());
        agrupados.put("Dado de baja", new ArrayList<>());

        // Routers
        if (DataManager.getInstance().getRouters() != null) {
            for (Router r : DataManager.getInstance().getRouters()) {
                String estado = r.getEstado();
                if (agrupados.containsKey(estado)) {
                    agrupados.get(estado).add("Router - " + r.getModelo());
                }
            }
        }

        // Switches
        if (DataManager.getInstance().getSwitches() != null) {
            for (Switch s : DataManager.getInstance().getSwitches()) {
                String estado = s.getEstado();
                if (agrupados.containsKey(estado)) {
                    agrupados.get(estado).add("Switch - " + s.getModelo());
                }
            }
        }

        // AccessPoints
        if (DataManager.getInstance().getAccessPoints() != null) {
            for (AccessPoint ap : DataManager.getInstance().getAccessPoints()) {
                String estado = ap.getEstado();
                if (agrupados.containsKey(estado)) {
                    agrupados.get(estado).add("AP - " + ap.getMarca() + " " + ap.getFrecuencia());
                }
            }
        }

        // Pasamos al adaptador
        adapter = new ReporteAdapter(agrupados);
        recyclerReporte.setLayoutManager(new LinearLayoutManager(this));
        recyclerReporte.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
