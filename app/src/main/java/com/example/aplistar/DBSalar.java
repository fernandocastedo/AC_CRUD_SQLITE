package com.example.aplistar;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class DBSalar extends SQLiteOpenHelper {
    public DBSalar(@Nullable Context context) {
        super(context, "DBSalar", null, 2);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        // Habilitar claves foráneas en SQLite
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE roles(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT UNIQUE NOT NULL, " +
                "descripcion TEXT)");


        db.execSQL("CREATE TABLE usuarios(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "apellido TEXT," +
                "correo TEXT UNIQUE," +
                "contrasena TEXT," +
                "telefono TEXT," +
                "fecha_nac TEXT," +
                "verificado INTEGER DEFAULT 0," +
                "rol_id INTEGER," +
                "FOREIGN KEY (rol_id) REFERENCES roles(id))");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }

    // ========== MÉTODOS PARA ROLES ==========
    public boolean insertarRol(String nombre, String descripcion) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("descripcion", descripcion);

        long resultado = db.insert("roles", null, values);
        return resultado != -1;
    }


    public ArrayList<Rol> obtenerRoles() {
        ArrayList<Rol> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM roles", null);
        if (cursor.moveToFirst()) {
            do {
                Rol rol = new Rol();
                rol.setId(cursor.getInt(0));
                rol.setNombre(cursor.getString(1));
                rol.setDescripcion(cursor.getString(2));
                lista.add(rol);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public boolean actualizarRol(int id, String nombre, String descripcion) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("descripcion", descripcion);
        int resultado = db.update("roles", values, "id=?", new String[]{String.valueOf(id)});
        return resultado > 0;
    }

    public boolean eliminarRol(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("roles", "id=?", new String[]{String.valueOf(id)});
        return resultado > 0;
    }

    public boolean insertarUsuario(String nombre, String apellido, String correo, String contrasena, String telefono, String fechaNac, Integer rolId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("apellido", apellido);
        values.put("correo", correo);
        values.put("contrasena", contrasena);
        values.put("telefono", telefono != null ? telefono : "");
        values.put("fecha_nac", fechaNac != null ? fechaNac : "");
        values.put("rol_id", rolId);
        long resultado = db.insert("usuarios", null, values);
        return resultado != -1;
    }

    public ArrayList<Usuario> obtenerUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios", null);
        if (cursor.moveToFirst()) {
            do {
                Usuario usuario = new Usuario();
                usuario.setId(cursor.getInt(0));
                usuario.setNombre(cursor.getString(1));
                usuario.setApellido(cursor.getString(2));
                usuario.setCorreo(cursor.getString(3));
                usuario.setContrasena(cursor.getString(4));
                usuario.setTelefono(cursor.getString(5));
                
                // Parsear fecha
                String fechaStr = cursor.getString(6);
                if (fechaStr != null && !fechaStr.isEmpty()) {
                    try {
                        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                        usuario.setFechaNacimiento(formato.parse(fechaStr));
                    } catch (ParseException e) {
                        usuario.setFechaNacimiento(null);
                    }
                } else {
                    usuario.setFechaNacimiento(null);
                }
                
                usuario.setRolId(cursor.isNull(8) ? null : cursor.getInt(8));
                lista.add(usuario);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public boolean actualizarUsuario(int id, String nombre, String apellido, String correo, String contrasena, String telefono, String fechaNac, Integer rolId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("apellido", apellido);
        values.put("correo", correo);
        values.put("contrasena", contrasena);
        values.put("telefono", telefono != null ? telefono : "");
        values.put("fecha_nac", fechaNac != null ? fechaNac : "");
        values.put("rol_id", rolId);
        int resultado = db.update("usuarios", values, "id=?", new String[]{String.valueOf(id)});
        return resultado > 0;
    }

    public boolean eliminarUsuario(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("usuarios", "id=?", new String[]{String.valueOf(id)});
        return resultado > 0;
    }
}
