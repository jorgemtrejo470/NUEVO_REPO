package com.example.menus;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        // Asociar el menú contextual al TextView
        TextView etiqueta = findViewById(R.id.textview);
        registerForContextMenu(etiqueta);
    }

    // MENÚ DE OPCIONES
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    // CREAR MENÚ CONTEXTUAL
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();

        // Cargar el menú y submenú anterior
        inflater.inflate(R.menu.options_menu, menu);

        // Cargar las opciones Editar y Eliminar
        inflater.inflate(R.menu.context_menu, menu);
    }

    // FUNCIONALIDAD DEL MENÚ CONTEXTUAL
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            Toast.makeText(this, "Abrir Configuración",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_help) {
            Toast.makeText(this, "Abrir Ayuda",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.exit) {
            Toast.makeText(this, "Le damos al botón salir",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_edit) {
            Toast.makeText(this, "Editar",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_delete) {
            Toast.makeText(this, "Eliminar",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // FUNCIONALIDAD DEL MENÚ DE OPCIONES
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_refrescar) {
            Toast.makeText(this, "Refrescando...",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_ajustes) {
            Toast.makeText(this, "Ajustes...",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_info) {
            Toast.makeText(this, "Información",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_acercade) {
            Toast.makeText(this, "Acerca de...",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
