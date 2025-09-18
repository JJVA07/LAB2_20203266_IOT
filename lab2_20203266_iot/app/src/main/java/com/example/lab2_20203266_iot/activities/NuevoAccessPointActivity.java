package com.example.lab2_20203266_iot.activities;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.models.AccessPoint;
import com.example.lab2_20203266_iot.utils.DataManager;

public class NuevoAccessPointActivity extends AppCompatActivity {

    private EditText edtMarca, edtAlcance;
    private Spinner spFrecuencia, spEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nuevo_access_point);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Crear Access Point");
        }

        // Vistas
        edtMarca = findViewById(R.id.edtMarca);
        edtAlcance = findViewById(R.id.edtAlcance);
        spFrecuencia = findViewById(R.id.spFrecuencia);
        spEstado = findViewById(R.id.spEstado);

        // Opciones de spinners
        String[] frecuencias = {"2.4 GHz", "5 GHz", "6 GHz"};
        spFrecuencia.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, frecuencias));

        String[] estados = {"Operativo", "En reparación", "Dado de baja"};
        spEstado.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, estados));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_guardar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_guardar) {
            saveAccessPoint();
            return true;
        } else if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void saveAccessPoint() {
        String marca = edtMarca.getText().toString();
        String alcance = edtAlcance.getText().toString();
        String frecuencia = spFrecuencia.getSelectedItem().toString();
        String estado = spEstado.getSelectedItem().toString();

        AccessPoint ap = new AccessPoint(marca, frecuencia, alcance, estado);
        DataManager.getInstance().addAccessPoint(ap);
        finish();
    }
}
