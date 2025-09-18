package com.example.lab2_20203266_iot.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.models.Router;

import java.util.List;

public class RouterAdapter extends RecyclerView.Adapter<RouterAdapter.RouterViewHolder> {

    private List<Router> routers;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public RouterAdapter(List<Router> routers, OnItemClickListener listener) {
        this.routers = routers;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RouterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_router, parent, false);
        return new RouterViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull RouterViewHolder holder, int position) {
        Router r = routers.get(position);
        holder.txtMarca.setText("Marca: " + r.getMarca());
        holder.txtModelo.setText("Modelo: " + r.getModelo());
        holder.txtVelocidad.setText("Velocidad: " + r.getVelocidad());
        holder.txtEstado.setText("Estado: " + r.getEstado());
    }

    @Override
    public int getItemCount() {
        return routers.size();
    }

    class RouterViewHolder extends RecyclerView.ViewHolder {
        TextView txtMarca, txtModelo, txtVelocidad, txtEstado;

        public RouterViewHolder(@NonNull View itemView) {
            super(itemView);
            txtMarca = itemView.findViewById(R.id.txtMarca);
            txtModelo = itemView.findViewById(R.id.txtModelo);
            txtVelocidad = itemView.findViewById(R.id.txtVelocidad);
            txtEstado = itemView.findViewById(R.id.txtEstado);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(getAdapterPosition());
                }
            });
        }
    }
}
