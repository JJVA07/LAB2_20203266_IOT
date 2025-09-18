package com.example.lab2_20203266_iot.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.models.Router;
import com.example.lab2_20203266_iot.utils.DataManager;

public class NuevoRouterActivity extends AppCompatActivity {

    private EditText edtMarca, edtModelo, edtVelocidad;
    private Spinner spEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nuevo_router);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Crear Router");

        edtMarca = findViewById(R.id.edtMarca);
        edtModelo = findViewById(R.id.edtModelo);
        edtVelocidad = findViewById(R.id.edtVelocidad);
        spEstado = findViewById(R.id.spEstado);

        String[] estados = {"Operativo", "En reparación", "Dado de baja"};
        spEstado.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, estados));

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String marca = edtMarca.getText().toString();
            String modelo = edtModelo.getText().toString();
            String velocidad = edtVelocidad.getText().toString();
            String estado = spEstado.getSelectedItem().toString();

            Router r = new Router(marca, modelo, velocidad, estado);
            DataManager.getInstance().addRouter(r);
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
