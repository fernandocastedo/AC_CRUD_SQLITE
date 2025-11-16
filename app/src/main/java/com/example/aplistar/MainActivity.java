package com.example.aplistar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnUsuarios, btnRoles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias
        btnUsuarios = findViewById(R.id.btnUsuarios);
        btnRoles = findViewById(R.id.btnRoles);

        // Navegación a actividades
        btnUsuarios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddUsuarioActivity.class);
                startActivity(intent);
            }
        });

        btnRoles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddRolActivity.class);
                startActivity(intent);
            }
        });
    }
}