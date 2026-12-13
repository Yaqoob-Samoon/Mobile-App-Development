package com.example.assmad;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    // Use 10.0.2.2 for Android Emulator.
    // If using a real device, use your computer's local IP (e.g., http://192.168.1.10:5000/)
    private static final String BASE_URL = "http://192.168.70.148:5000/";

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