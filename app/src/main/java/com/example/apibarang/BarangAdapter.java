package com.example.apibarang;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.BarangViewHolder> {
    private List<Barang> barangList;

    public BarangAdapter(List<Barang> barangList) {
        this.barangList = barangList;
    }

    @NonNull
    @Override
    public BarangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Arahkan ke item_barang.xml yang baru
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

        // Contoh klik tombol hapus (bisa kamu fungsikan nanti)
        // holder.btnDelete.setOnClickListener(v -> { ... });
    }

    @Override
    public int getItemCount() {
        return barangList == null ? 0 : barangList.size();
    }

    static class BarangViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaBarang, tvKategori, tvHarga, tvStok;
        View btnEdit, btnDelete;

        public BarangViewHolder(@NonNull View itemView) {
            super(itemView);
            // Sesuaikan ID dengan yang ada di item_barang.xml
            tvNamaBarang = itemView.findViewById(R.id.tvNamaBarang);
            tvKategori = itemView.findViewById(R.id.tvKategori);
            tvHarga = itemView.findViewById(R.id.tvHarga);
            tvStok = itemView.findViewById(R.id.tvStok);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}