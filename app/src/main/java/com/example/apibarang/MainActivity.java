package com.example.apibarang;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate; // <-- Jangan lupa import ini
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BarangAdapter adapter;
    private FloatingActionButton fabTambah;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        fabTambah = findViewById(R.id.fabTambah);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Panggil data pertama kali
        fetchDataBarang();

        // Klik FAB untuk Tambah Data (Parameter null karena data baru)
        fabTambah.setOnClickListener(v -> showFormDialog(null));
    }

    // ==========================================
    // FUNGSI READ (GET ALL)
    // ==========================================
    private void fetchDataBarang() {
        ApiService apiService = RetrofitClient.getApiService();
        apiService.getAllBarang().enqueue(new Callback<ApiResponse<List<Barang>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<Barang>>> call, Response<ApiResponse<List<Barang>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Barang> daftarBarang = response.body().getData();

                    // Setup Adapter dengan Click Listener
                    adapter = new BarangAdapter(daftarBarang, new BarangAdapter.OnItemClickListener() {
                        @Override
                        public void onEditClick(Barang barang) {
                            showFormDialog(barang); // Panggil dialog dengan data yang ada
                        }

                        @Override
                        public void onDeleteClick(Barang barang) {
                            showDeleteConfirmDialog(barang); // Konfirmasi Hapus
                        }
                    });
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(MainActivity.this, "Gagal mengambil data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Barang>>> call, Throwable t) {
                Log.e("API_ERROR", "Error: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Koneksi Error: Cek Server/IP", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ==========================================
    // FUNGSI MENAMPILKAN DIALOG FORM (CREATE & UPDATE)
    // ==========================================
    private void showFormDialog(Barang barang) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_form_barang, null);
        builder.setView(view);

        TextView tvTitle = view.findViewById(R.id.tvDialogTitle);
        EditText etNama = view.findViewById(R.id.etNamaBarang);
        EditText etKategori = view.findViewById(R.id.etKategori);
        EditText etHarga = view.findViewById(R.id.etHarga);
        EditText etStok = view.findViewById(R.id.etStok);
        Button btnBatal = view.findViewById(R.id.btnBatal);
        Button btnSimpan = view.findViewById(R.id.btnSimpan);

        boolean isEditMode = (barang != null);

        if (isEditMode) {
            tvTitle.setText("Edit Barang");
            etNama.setText(barang.getNamaBarang());
            etKategori.setText(barang.getKategori());
            etStok.setText(String.valueOf(barang.getStok()));

            // Mengubah format harga (Double) menjadi string 18.000.000 tanpa E7
            String hargaFormatted = String.format(java.util.Locale.US, "%,.0f", barang.getHarga()).replace(',', '.');
            etHarga.setText(hargaFormatted);
        } else {
            tvTitle.setText("Tambah Barang");
        }

        AlertDialog dialog = builder.create();

        // Membuat background dialog menjadi transparan agar sudut melengkung CardView terlihat
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
        }

        btnBatal.setOnClickListener(v -> dialog.dismiss());

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String kategori = etKategori.getText().toString().trim();
            String hargaStr = etHarga.getText().toString().trim();
            String stokStr = etStok.getText().toString().trim();

            if (nama.isEmpty() || kategori.isEmpty() || hargaStr.isEmpty() || stokStr.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            // HILANGKAN TITIK sebelum di-parse ke Double agar tidak force close!
            String hargaBersih = hargaStr.replace(".", "");

            double harga = Double.parseDouble(hargaBersih);
            int stok = Integer.parseInt(stokStr);

            Barang inputBarang = new Barang(nama, kategori, stok, harga);

            if (isEditMode) {
                updateBarang(barang.getId(), inputBarang);
            } else {
                tambahBarang(inputBarang);
            }
            dialog.dismiss();
        });

        dialog.show();
    }

    // ==========================================
    // FUNGSI CREATE (POST)
    // ==========================================
    private void tambahBarang(Barang barang) {
        RetrofitClient.getApiService().createBarang(barang).enqueue(new Callback<ApiResponse<Barang>>() {
            @Override
            public void onResponse(Call<ApiResponse<Barang>> call, Response<ApiResponse<Barang>> response) {
                Toast.makeText(MainActivity.this, "Barang berhasil ditambah!", Toast.LENGTH_SHORT).show();
                fetchDataBarang();
            }

            @Override
            public void onFailure(Call<ApiResponse<Barang>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal menambah barang", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ==========================================
    // FUNGSI UPDATE (PUT)
    // ==========================================
    private void updateBarang(String id, Barang barang) {
        RetrofitClient.getApiService().updateBarang(id, barang).enqueue(new Callback<ApiResponse<Barang>>() {
            @Override
            public void onResponse(Call<ApiResponse<Barang>> call, Response<ApiResponse<Barang>> response) {
                Toast.makeText(MainActivity.this, "Barang berhasil diupdate!", Toast.LENGTH_SHORT).show();
                fetchDataBarang();
            }

            @Override
            public void onFailure(Call<ApiResponse<Barang>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal mengupdate barang", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ==========================================
    // FUNGSI DELETE DENGAN KONFIRMASI (DELETE)
    // ==========================================
    private void showDeleteConfirmDialog(Barang barang) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Barang")
                .setMessage("Yakin ingin menghapus " + barang.getNamaBarang() + "?")
                .setPositiveButton("Hapus", (dialog, which) -> hapusBarang(barang.getId()))
                .setNegativeButton("Batal", null)
                .show();
    }

    private void hapusBarang(String id) {
        RetrofitClient.getApiService().deleteBarang(id).enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                Toast.makeText(MainActivity.this, "Barang berhasil dihapus!", Toast.LENGTH_SHORT).show();
                fetchDataBarang();
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal menghapus barang", Toast.LENGTH_SHORT).show();
            }
        });
    }
}