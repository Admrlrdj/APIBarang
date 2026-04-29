package com.example.apibarang;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvBarang;
    private BarangAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvBarang = findViewById(R.id.rvBarang);
        rvBarang.setLayoutManager(new LinearLayoutManager(this));

        tampilDataBarang();
    }

    private void tampilDataBarang() {
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        Call<List<Barang>> call = apiService.getSemuaBarang();

        call.enqueue(new Callback<List<Barang>>() {
            @Override
            public void onResponse(Call<List<Barang>> call, Response<List<Barang>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Barang> listBarang = response.body();
                    adapter = new BarangAdapter(listBarang);
                    rvBarang.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Barang>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal ambil data: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}