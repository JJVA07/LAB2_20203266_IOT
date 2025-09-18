package com.example.lab2_20203266_iot.activities;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.models.AccessPoint;
import com.example.lab2_20203266_iot.utils.DataManager;

public class EditarAccessPointActivity extends AppCompatActivity {

    private EditText edtMarca, edtAlcance;
    private Spinner spFrecuencia, spEstado;
    private int index;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_access_point);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Editar Access Point");

        edtMarca = findViewById(R.id.edtMarca);
        edtAlcance = findViewById(R.id.edtAlcance);
        spFrecuencia = findViewById(R.id.spFrecuencia);
        spEstado = findViewById(R.id.spEstado);

        String[] frecuencias = {"2.4 GHz", "5 GHz"};
        spFrecuencia.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, frecuencias));

        String[] estados = {"Operativo", "En Reparación", "Dado de baja"};
        spEstado.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, estados));

        index = getIntent().getIntExtra("index", -1);
        AccessPoint ap = DataManager.getInstance().getAccessPoints().get(index);

        edtMarca.setText(ap.getMarca());
        edtAlcance.setText(ap.getAlcance());
        spFrecuencia.setSelection(((ArrayAdapter) spFrecuencia.getAdapter()).getPosition(ap.getFrecuencia()));
        spEstado.setSelection(((ArrayAdapter) spEstado.getAdapter()).getPosition(ap.getEstado()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_editar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_guardar) {
            saveAccessPoint();
            return true;
        } else if (id == R.id.action_borrar) {
            deleteAccessPoint();
            return true;
        } else if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void saveAccessPoint() {
        AccessPoint nuevo = new AccessPoint(
                edtMarca.getText().toString(),
                spFrecuencia.getSelectedItem().toString(),
                edtAlcance.getText().toString(),
                spEstado.getSelectedItem().toString()
        );
        DataManager.getInstance().updateAccessPoint(index, nuevo);
        finish();
    }

    private void deleteAccessPoint() {
        new AlertDialog.Builder(this)
                .setMessage("¿Está seguro de borrar este Access Point?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    DataManager.getInstance().deleteAccessPoint(index);
                    finish();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
