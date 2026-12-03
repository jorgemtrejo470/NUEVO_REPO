package com.example.lista_compra;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText edtNombre, edtCantidad;
    private Button btnAnadir;
    private ListView listViewCompras;

    private ArrayList<Item> lista;
    private ShoppingListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombre = findViewById(R.id.edtNombre);
        edtCantidad = findViewById(R.id.edtCantidad);
        btnAnadir = findViewById(R.id.btnAnadir);
        listViewCompras = findViewById(R.id.listViewCompras);

        lista = new ArrayList<>();

        adapter = new ShoppingListAdapter(this, lista);

        listViewCompras.setAdapter(adapter);

        btnAnadir.setOnClickListener(v -> anadirArticulo());
    }

    private void anadirArticulo() {

        String nombre = edtNombre.getText().toString().trim();
        String cantidadTexto = edtCantidad.getText().toString().trim();

        if (nombre.isEmpty()) {
            edtNombre.setError(getString(R.string.error_nombre));
            edtNombre.requestFocus();
            return;
        }

        if (cantidadTexto.isEmpty()) {
            edtCantidad.setError(getString(R.string.error_cantidad));
            edtCantidad.requestFocus();
            return;
        }

        int cantidad;

        try {
            cantidad = Integer.parseInt(cantidadTexto);

            if (cantidad <= 0) {
                edtCantidad.setError(getString(R.string.error_cantidad));
                edtCantidad.requestFocus();
                return;
            }

        } catch (NumberFormatException e) {
            edtCantidad.setError(getString(R.string.error_cantidad));
            edtCantidad.requestFocus();
            return;
        }

        int imagen = obtenerImagen(nombre);

        Item item = new Item(nombre, cantidad, imagen);

        lista.add(item);

        adapter.notifyDataSetChanged();

        edtNombre.setText("");
        edtCantidad.setText("");

        edtNombre.requestFocus();

        Toast.makeText(this,
                getString(R.string.articulo_anadido),
                Toast.LENGTH_SHORT).show();
    }
    private int obtenerImagen(String nombre) {

        switch (nombre.toLowerCase().trim()) {

            case "leche":
                return R.drawable.leche;

            case "pan":
                return R.drawable.pan;

            case "manzana":
                return R.drawable.manzana;

            case "huevos":
                return R.drawable.huevos;

            default:
                return R.drawable.ic_launcher_foreground;
        }
    }
}
