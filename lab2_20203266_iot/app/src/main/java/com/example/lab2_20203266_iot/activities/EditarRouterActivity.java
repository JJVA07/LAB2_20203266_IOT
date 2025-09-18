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
import com.example.lab2_20203266_iot.models.Router;
import com.example.lab2_20203266_iot.utils.DataManager;

public class EditarRouterActivity extends AppCompatActivity {

    private EditText edtMarca, edtModelo, edtVelocidad;
    private Spinner spEstado;
    private int index;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_router);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Editar Router");
        }

        index = getIntent().getIntExtra("index", -1);

        edtMarca = findViewById(R.id.edtMarca);
        edtModelo = findViewById(R.id.edtModelo);
        edtVelocidad = findViewById(R.id.edtVelocidad);
        spEstado = findViewById(R.id.spEstado);

        String[] estados = {"Operativo", "En reparación", "Dado de baja"};
        spEstado.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, estados));

        Router r = DataManager.getInstance().getRouters().get(index);
        edtMarca.setText(r.getMarca());
        edtModelo.setText(r.getModelo());
        edtVelocidad.setText(r.getVelocidad());
        spEstado.setSelection(((ArrayAdapter<String>) spEstado.getAdapter()).getPosition(r.getEstado()));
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
            Router nuevo = new Router(
                    edtMarca.getText().toString(),
                    edtModelo.getText().toString(),
                    edtVelocidad.getText().toString(),
                    spEstado.getSelectedItem().toString()
            );
            DataManager.getInstance().updateRouter(index, nuevo);
            finish();
            return true;

        } else if (id == R.id.action_borrar) {
            new AlertDialog.Builder(this)
                    .setMessage("¿Está seguro que desea borrar este router?")
                    .setPositiveButton("Aceptar", (dialog, which) -> {
                        DataManager.getInstance().deleteRouter(index);
                        finish();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
            return true;

        } else if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
