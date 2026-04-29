package com.example.apibarang;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("api/barang") // Sesuaikan dengan endpoint di server.js
    Call<List<Barang>> getSemuaBarang();
}
