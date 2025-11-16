package com.example.aplistar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RolAdapter extends RecyclerView.Adapter<RolAdapter.RolViewHolder> {
    private ArrayList<Rol> listaRoles;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditarClick(Rol rol);
        void onEliminarClick(Rol rol);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public RolAdapter(ArrayList<Rol> listaRoles) {
        this.listaRoles = listaRoles;
    }

    @NonNull
    @Override
    public RolViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_rol, parent, false);
        return new RolViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RolViewHolder holder, int position) {
        Rol rol = listaRoles.get(position);
        holder.tvNombre.setText(rol.getNombre());
        holder.tvDescripcion.setText(rol.getDescripcion() != null ? rol.getDescripcion() : "Sin descripción");

        holder.btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEditarClick(rol);
                }
            }
        });

        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEliminarClick(rol);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaRoles.size();
    }

    public static class RolViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDescripcion;
        Button btnEditar, btnEliminar;

        public RolViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreRol);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcionRol);
            btnEditar = itemView.findViewById(R.id.btnEditarRol);
            btnEliminar = itemView.findViewById(R.id.btnEliminarRol);
        }
    }
}

