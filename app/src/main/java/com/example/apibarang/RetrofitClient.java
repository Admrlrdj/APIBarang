package com.example.apibarang;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    // Gunakan 10.0.2.2 jika pakai Emulator.
    // Jika HP fisik (dicolok kabel), gunakan IP Address WiFi laptopmu (misal: 192.168.1.x)
    private static final String BASE_URL = "http://192.168.137.1:3000/";
    private static Retrofit retrofit;

    public static ApiService getApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiService.class);
    }
}