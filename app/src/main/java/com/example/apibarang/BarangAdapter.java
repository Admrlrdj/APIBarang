package com.example.apibarang;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.BarangViewHolder> {
    private List<Barang> barangList;
    private OnItemClickListener listener;

    // Interface untuk menangani klik edit dan delete
    public interface OnItemClickListener {
        void onEditClick(Barang barang);
        void onDeleteClick(Barang barang);
    }

    public BarangAdapter(List<Barang> barangList, OnItemClickListener listener) {
        this.barangList = barangList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BarangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_barang, parent, false);
        return new BarangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BarangViewHolder holder, int position) {
        Barang barang = barangList.get(position);
        holder.tvNamaBarang.setText(barang.getNamaBarang());
        holder.tvKategori.setText(barang.getKategori());
        holder.tvHarga.setText("Rp " + String.format("%,.0f", barang.getHarga()));
        holder.tvStok.setText("Stok: " + barang.getStok());

        // Pasang listener pada tombol Edit dan Delete
        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(barang));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(barang));
    }

    @Override
    public int getItemCount() {
        return barangList == null ? 0 : barangList.size();
    }

    static class BarangViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaBarang, tvKategori, tvHarga, tvStok;
        ImageButton btnEdit, btnDelete;

        public BarangViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaBarang = itemView.findViewById(R.id.tvNamaBarang);
            tvKategori = itemView.findViewById(R.id.tvKategori);
            tvHarga = itemView.findViewById(R.id.tvHarga);
            tvStok = itemView.findViewById(R.id.tvStok);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}