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
import com.example.lab2_20203266_iot.models.Switch;
import com.example.lab2_20203266_iot.utils.DataManager;

public class NuevoSwitchActivity extends AppCompatActivity {

    private EditText edtMarca, edtModelo, edtPuertos;
    private Spinner spTipo, spEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nuevo_switch);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Crear Switch");

        edtMarca = findViewById(R.id.edtMarca);
        edtModelo = findViewById(R.id.edtModelo);
        edtPuertos = findViewById(R.id.edtPuertos);
        spTipo = findViewById(R.id.spTipo);
        spEstado = findViewById(R.id.spEstado);

        String[] tipos = {"Administrable", "No Administrable"};
        spTipo.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tipos));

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
        if (item.getItemId() == R.id.action_guardar) {
            saveSwitch();
            return true;
        } else if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void saveSwitch() {
        Switch s = new Switch(
                edtMarca.getText().toString(),
                edtModelo.getText().toString(),
                edtPuertos.getText().toString(),
                spTipo.getSelectedItem().toString(),
                spEstado.getSelectedItem().toString()
        );

        DataManager.getInstance().addSwitch(s);
        finish();
    }
}
