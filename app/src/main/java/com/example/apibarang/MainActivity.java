package com.example.apibarang;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BarangAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan kamu punya RecyclerView dengan id recycler_view di activity_main.xml
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fetchDataBarang();
    }

    private void fetchDataBarang() {
        ApiService apiService = RetrofitClient.getApiService();
        apiService.getAllBarang().enqueue(new Callback<ApiResponse<List<Barang>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<Barang>>> call, Response<ApiResponse<List<Barang>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Barang> daftarBarang = response.body().getData();
                    adapter = new BarangAdapter(daftarBarang);
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(MainActivity.this, "Gagal mengambil data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Barang>>> call, Throwable t) {
                Log.e("API_ERROR", "Error: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Koneksi Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Contoh memanggil fungsi Create (Bisa kamu panggil saat tombol tambah diklik)
    private void tambahBarangDummy() {
        Barang barangBaru = new Barang("Mouse Logitech", "Elektronik", 50, 150000);
        RetrofitClient.getApiService().createBarang(barangBaru).enqueue(new Callback<ApiResponse<Barang>>() {
            @Override
            public void onResponse(Call<ApiResponse<Barang>> call, Response<ApiResponse<Barang>> response) {
                Toast.makeText(MainActivity.this, "Berhasil ditambah!", Toast.LENGTH_SHORT).show();
                fetchDataBarang(); // Refresh list
            }

            @Override
            public void onFailure(Call<ApiResponse<Barang>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal ditambah", Toast.LENGTH_SHORT).show();
            }
        });
    }
}