package com.example.lab2_20203266_iot.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab2_20203266_iot.R;
import com.example.lab2_20203266_iot.models.AccessPoint;

import java.util.List;

public class AccessPointAdapter extends RecyclerView.Adapter<AccessPointAdapter.AccessPointViewHolder> {

    private List<AccessPoint> accessPoints;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public AccessPointAdapter(List<AccessPoint> accessPoints, OnItemClickListener listener) {
        this.accessPoints = accessPoints;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AccessPointViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_access_point, parent, false);
        return new AccessPointViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AccessPointViewHolder holder, int position) {
        AccessPoint ap = accessPoints.get(position);
        holder.txtMarca.setText("Marca: " + ap.getMarca());
        holder.txtFrecuencia.setText("Frecuencia: " + ap.getFrecuencia());
        holder.txtAlcance.setText("Alcance: " + ap.getAlcance());
        holder.txtEstado.setText("Estado: " + ap.getEstado());
    }

    @Override
    public int getItemCount() {
        return accessPoints.size();
    }

    class AccessPointViewHolder extends RecyclerView.ViewHolder {
        TextView txtMarca, txtFrecuencia, txtAlcance, txtEstado;

        public AccessPointViewHolder(@NonNull View itemView) {
            super(itemView);
            txtMarca = itemView.findViewById(R.id.txtMarca);
            txtFrecuencia = itemView.findViewById(R.id.txtFrecuencia);
            txtAlcance = itemView.findViewById(R.id.txtAlcance);
            txtEstado = itemView.findViewById(R.id.txtEstado);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(getAdapterPosition());
                }
            });
        }
    }
}
