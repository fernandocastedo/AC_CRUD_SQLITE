package com.example.aplistar;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AddRolActivity extends AppCompatActivity {
    EditText edtNombreRol, edtDescripcionRol;
    Button btnGuardarRol;
    RecyclerView rvRoles;
    DBSalar db;
    RolAdapter adapter;
    ArrayList<Rol> listaRoles;
    private int rolIdEditar = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_rol);

        // Referencias
        edtNombreRol = findViewById(R.id.edtNombreRol);
        edtDescripcionRol = findViewById(R.id.edtDescripcionRol);
        btnGuardarRol = findViewById(R.id.btnGuardarRol);
        rvRoles = findViewById(R.id.rvRoles);

        db = new DBSalar(this);

        // Configurar RecyclerView
        rvRoles.setLayoutManager(new LinearLayoutManager(this));

        // Cargar lista inicial
        cargarRoles();

        btnGuardarRol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombreRol.getText().toString().trim();
                String descripcion = edtDescripcionRol.getText().toString().trim();

                if (nombre.isEmpty()) {
                    Toast.makeText(AddRolActivity.this, "Ingrese un nombre", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean exito;
                if (rolIdEditar == -1) {
                    // Insertar nuevo
                    exito = db.insertarRol(nombre, descripcion);
                    if (exito) {
                        Toast.makeText(AddRolActivity.this, "Rol insertado", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // Actualizar existente
                    exito = db.actualizarRol(rolIdEditar, nombre, descripcion);
                    if (exito) {
                        Toast.makeText(AddRolActivity.this, "Rol actualizado", Toast.LENGTH_SHORT).show();
                        rolIdEditar = -1;
                        btnGuardarRol.setText("Guardar Rol");
                    }
                }

                if (exito) {
                    edtNombreRol.setText("");
                    edtDescripcionRol.setText("");
                    cargarRoles();
                } else {
                    Toast.makeText(AddRolActivity.this, "Error al guardar (nombre duplicado)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();
        adapter = new RolAdapter(listaRoles);
        adapter.setOnItemClickListener(new RolAdapter.OnItemClickListener() {
            @Override
            public void onEditarClick(Rol rol) {
                edtNombreRol.setText(rol.getNombre());
                edtDescripcionRol.setText(rol.getDescripcion());
                rolIdEditar = rol.getId();
                btnGuardarRol.setText("Actualizar Rol");
            }

            @Override
            public void onEliminarClick(Rol rol) {
                new AlertDialog.Builder(AddRolActivity.this)
                        .setTitle("Confirmar eliminación")
                        .setMessage("¿Está seguro de eliminar el rol: " + rol.getNombre() + "?")
                        .setPositiveButton("Eliminar", (dialog, which) -> {
                            boolean exito = db.eliminarRol(rol.getId());
                            if (exito) {
                                Toast.makeText(AddRolActivity.this, "Rol eliminado", Toast.LENGTH_SHORT).show();
                                cargarRoles();
                            } else {
                                Toast.makeText(AddRolActivity.this, "Error al eliminar", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        });
        rvRoles.setAdapter(adapter);
    }
}

