package com.example.assmad;

import com.google.gson.JsonObject;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {
    // GET request to root "/"
    @GET("/")
    Call<List<Employee>> getEmployees();

    // POST request to "/add"
    @POST("/add")
    Call<JsonObject> createEmployee(@Body EmployeeRequest employee);
}