package com.example.asss3; // <--- FIXED PACKAGE NAME

import com.google.gson.JsonObject;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {
    @GET("/")
    Call<List<Employee>> getEmployees();

    @POST("/add")
    Call<JsonObject> createEmployee(@Body EmployeeRequest employee);
}