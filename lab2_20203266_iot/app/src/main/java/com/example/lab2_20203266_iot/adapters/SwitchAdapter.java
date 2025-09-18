package com.example.lab2_20203266_iot.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.models.Switch;

import java.util.List;

public class SwitchAdapter extends RecyclerView.Adapter<SwitchAdapter.SwitchViewHolder> {

    private List<Switch> switches;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public SwitchAdapter(List<Switch> switches, OnItemClickListener listener) {
        this.switches = switches;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SwitchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_switch, parent, false);
        return new SwitchViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SwitchViewHolder holder, int position) {
        Switch s = switches.get(position);
        holder.txtMarca.setText("Marca: " + s.getMarca());
        holder.txtModelo.setText("Modelo: " + s.getModelo());
        holder.txtPuertos.setText("Puertos: " + s.getPuertos());
        holder.txtTipo.setText("Tipo: " + s.getTipo());
        holder.txtEstado.setText("Estado: " + s.getEstado());
    }

    @Override
    public int getItemCount() {
        return switches.size();
    }

    class SwitchViewHolder extends RecyclerView.ViewHolder {
        TextView txtMarca, txtModelo, txtPuertos, txtTipo, txtEstado;

        public SwitchViewHolder(@NonNull View itemView) {
            super(itemView);
            txtMarca = itemView.findViewById(R.id.txtMarca);
            txtModelo = itemView.findViewById(R.id.txtModelo);
            txtPuertos = itemView.findViewById(R.id.txtPuertos);
            txtTipo = itemView.findViewById(R.id.txtTipo);
            txtEstado = itemView.findViewById(R.id.txtEstado);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(getAdapterPosition());
                }
            });
        }
    }
}
