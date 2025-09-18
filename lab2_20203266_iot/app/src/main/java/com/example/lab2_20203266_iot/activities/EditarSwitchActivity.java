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
import com.example.lab2_20203266_iot.models.Switch;
import com.example.lab2_20203266_iot.utils.DataManager;

public class EditarSwitchActivity extends AppCompatActivity {

    private EditText edtMarca, edtModelo, edtPuertos;
    private Spinner spTipo, spEstado;
    private int index;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_switch);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Editar Switch");

        index = getIntent().getIntExtra("index", -1);

        edtMarca = findViewById(R.id.edtMarca);
        edtModelo = findViewById(R.id.edtModelo);
        edtPuertos = findViewById(R.id.edtPuertos);
        spTipo = findViewById(R.id.spTipo);
        spEstado = findViewById(R.id.spEstado);

        String[] tipos = {"Administrable", "No Administrable"};
        spTipo.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tipos));

        String[] estados = {"Operativo", "En reparación", "Dado de baja"};
        spEstado.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, estados));

        Switch sw = DataManager.getInstance().getSwitches().get(index);
        edtMarca.setText(sw.getMarca());
        edtModelo.setText(sw.getModelo());
        edtPuertos.setText(sw.getPuertos());
        spTipo.setSelection(((ArrayAdapter) spTipo.getAdapter()).getPosition(sw.getTipo()));
        spEstado.setSelection(((ArrayAdapter) spEstado.getAdapter()).getPosition(sw.getEstado()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_editar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_guardar) {
            saveSwitch();
            return true;
        } else if (item.getItemId() == R.id.action_borrar) {
            new AlertDialog.Builder(this)
                    .setMessage("¿Está seguro que desea borrar este Switch?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        DataManager.getInstance().deleteSwitch(index);
                        finish();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
            return true;
        } else if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void saveSwitch() {
        Switch nuevo = new Switch(
                edtMarca.getText().toString(),
                edtModelo.getText().toString(),
                edtPuertos.getText().toString(),
                spTipo.getSelectedItem().toString(),
                spEstado.getSelectedItem().toString()
        );
        DataManager.getInstance().updateSwitch(index, nuevo);
        finish();
    }
}
