package com.example.lista_compra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Item> lista;
    private LayoutInflater inflater;

    public ShoppingListAdapter(Context context, ArrayList<Item> lista) {
        this.context = context;
        this.lista = lista;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_shopping, parent, false);
        }

        ImageView imgProducto = convertView.findViewById(R.id.imgProducto);
        TextView txtNombre = convertView.findViewById(R.id.txtNombre);
        TextView txtCantidad = convertView.findViewById(R.id.txtCantidad);
        Button btnEliminar = convertView.findViewById(R.id.btnEliminar);

        Item item = lista.get(position);

        txtNombre.setText(item.getNombre());
        txtCantidad.setText("Cantidad: " + item.getCantidad());

        imgProducto.setImageResource(item.getImagen());

        btnEliminar.setOnClickListener(v -> {
            lista.remove(position);
            notifyDataSetChanged();
        });

        return convertView;
    }
}
