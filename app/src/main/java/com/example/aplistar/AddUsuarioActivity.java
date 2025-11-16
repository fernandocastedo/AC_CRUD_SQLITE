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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class AddUsuarioActivity extends AppCompatActivity {
    EditText edtNombreUsuario, edtApellidoUsuario, edtCorreo, edtContrasena, edtTelefono, edtFechaNac;
    Button btnGuardarUsuario;
    RecyclerView rvUsuarios;
    DBSalar db;
    UsuarioAdapter adapter;
    ArrayList<Usuario> listaUsuarios;
    ArrayList<Rol> listaRoles;
    private int usuarioIdEditar = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_usuario);

        // Referencias
        edtNombreUsuario = findViewById(R.id.edtNombreUsuario);
        edtApellidoUsuario = findViewById(R.id.edtApellidoUsuario);
        edtCorreo = findViewById(R.id.edtCorreo);
        edtContrasena = findViewById(R.id.edtContrasena);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtFechaNac = findViewById(R.id.edtFechaNac);
        btnGuardarUsuario = findViewById(R.id.btnGuardarUsuario);
        rvUsuarios = findViewById(R.id.rvUsuarios);

        db = new DBSalar(this);

        // Configurar RecyclerView
        rvUsuarios.setLayoutManager(new LinearLayoutManager(this));

        // Cargar lista inicial
        cargarUsuarios();

        btnGuardarUsuario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombreUsuario.getText().toString().trim();
                String apellido = edtApellidoUsuario.getText().toString().trim();
                String correo = edtCorreo.getText().toString().trim();
                String contrasena = edtContrasena.getText().toString().trim();
                String telefono = edtTelefono.getText().toString().trim();
                String fechaNac = edtFechaNac.getText().toString().trim();

                if (nombre.isEmpty()) {
                    Toast.makeText(AddUsuarioActivity.this, "Ingrese un nombre", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (correo.isEmpty()) {
                    Toast.makeText(AddUsuarioActivity.this, "Ingrese un correo", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (contrasena.isEmpty()) {
                    Toast.makeText(AddUsuarioActivity.this, "Ingrese una contraseña", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Validar formato de fecha si se proporciona
                if (!fechaNac.isEmpty()) {
                    try {
                        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                        formato.parse(fechaNac);
                    } catch (ParseException e) {
                        Toast.makeText(AddUsuarioActivity.this, "Formato de fecha inválido. Use yyyy-MM-dd", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                // Obtener rol (por ahora null, se puede agregar un spinner después)
                Integer rolId = null;

                boolean exito;
                if (usuarioIdEditar == -1) {
                    // Insertar nuevo
                    exito = db.insertarUsuario(nombre, apellido, correo, contrasena, 
                            telefono.isEmpty() ? null : telefono, 
                            fechaNac.isEmpty() ? null : fechaNac, 
                            rolId);
                    if (exito) {
                        Toast.makeText(AddUsuarioActivity.this, "Usuario insertado", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // Actualizar existente
                    exito = db.actualizarUsuario(usuarioIdEditar, nombre, apellido, correo, contrasena,
                            telefono.isEmpty() ? null : telefono,
                            fechaNac.isEmpty() ? null : fechaNac,
                            rolId);
                    if (exito) {
                        Toast.makeText(AddUsuarioActivity.this, "Usuario actualizado", Toast.LENGTH_SHORT).show();
                        usuarioIdEditar = -1;
                        btnGuardarUsuario.setText("Guardar Usuario");
                    }
                }

                if (exito) {
                    edtNombreUsuario.setText("");
                    edtApellidoUsuario.setText("");
                    edtCorreo.setText("");
                    edtContrasena.setText("");
                    edtTelefono.setText("");
                    edtFechaNac.setText("");
                    cargarUsuarios();
                } else {
                    Toast.makeText(AddUsuarioActivity.this, "Error al guardar (correo duplicado)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarUsuarios() {
        listaUsuarios = db.obtenerUsuarios();
        adapter = new UsuarioAdapter(listaUsuarios);
        adapter.setOnItemClickListener(new UsuarioAdapter.OnItemClickListener() {
            @Override
            public void onEditarClick(Usuario usuario) {
                edtNombreUsuario.setText(usuario.getNombre());
                edtApellidoUsuario.setText(usuario.getApellido());
                edtCorreo.setText(usuario.getCorreo());
                edtContrasena.setText(usuario.getContrasena());
                edtTelefono.setText(usuario.getTelefono() != null ? usuario.getTelefono() : "");
                
                if (usuario.getFechaNacimiento() != null) {
                    SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    edtFechaNac.setText(formato.format(usuario.getFechaNacimiento()));
                } else {
                    edtFechaNac.setText("");
                }
                
                usuarioIdEditar = usuario.getId();
                btnGuardarUsuario.setText("Actualizar Usuario");
            }

            @Override
            public void onEliminarClick(Usuario usuario) {
                new AlertDialog.Builder(AddUsuarioActivity.this)
                        .setTitle("Confirmar eliminación")
                        .setMessage("¿Está seguro de eliminar el usuario: " + usuario.getNombre() + " " + usuario.getApellido() + "?")
                        .setPositiveButton("Eliminar", (dialog, which) -> {
                            boolean exito = db.eliminarUsuario(usuario.getId());
                            if (exito) {
                                Toast.makeText(AddUsuarioActivity.this, "Usuario eliminado", Toast.LENGTH_SHORT).show();
                                cargarUsuarios();
                            } else {
                                Toast.makeText(AddUsuarioActivity.this, "Error al eliminar", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        });
        rvUsuarios.setAdapter(adapter);
    }
}

