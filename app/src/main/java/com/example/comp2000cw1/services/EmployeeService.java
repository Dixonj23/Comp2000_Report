package com.example.comp2000cw1.services;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.comp2000cw1.classes.Employee;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.List;

public class EmployeeService {
    private static final String BASE_URL = "http://10.224.41.11/comp2000";
    private static RequestQueue requestQueue;
    private static final Gson gson = new Gson();
    // Initialize RequestQueue if needed
    private static void initQueue(Context context) {
        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(context.getApplicationContext());
        }
    }
    public static void getAllEmployees(Context context, EmployeeCallback callback) {
        initQueue(context);
        String url = BASE_URL + "/employees";

        // Pass the Volley error to the callback's onError method
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        // Parse the JSON response to a list of employees
                        Type listType = new TypeToken<List<Employee>>() {}.getType();
                        List<Employee> employees = gson.fromJson(response.toString(), listType);
                        // Pass the employees list to the callback's onSuccess method
                        callback.onSuccess(employees);
                    } catch (Exception e) {
                        // If parsing fails, pass the error to the callback's onError method
                        callback.onError(new Exception("Error parsing employee data", e));
                    }
                },
                callback::onError
        );

        requestQueue.add(request);
    }
    public static void getEmployeeById(Context context, int id, EmployeeCallback callback) {
        initQueue(context);
        String url = BASE_URL + "/employees/get/" + id;

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        Employee employee = gson.fromJson(response.toString(), Employee.class);
                        // Pass the employee to the callback
                        callback.onSuccess(employee);
                    } catch (Exception e) {
                        callback.onError(new Exception("Parsing error: " + e.getMessage()));
                    }
                },
                error -> {
                    // Pass the error to the callback
                    callback.onError(new Exception("Error retrieving employee by ID: " + error.getMessage()));
                }
        );
        requestQueue.add(request);
    }
    public static void addEmployee(Context context, Employee employee,  EmployeeCallback callback) {
        initQueue(context);
        String url = BASE_URL + "/employees/add";
        try {
            JSONObject jsonRequest = new JSONObject(gson.toJson(employee));
            JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, jsonRequest,
                    response -> {
                        // onSuccess behavior - Log the success message from the API response
                        String message = response.optString("message", "Employee added successfully");
                        Log.d("EmployeeService", message);
                        callback.onSuccess(employee);
                    },
                    error -> {
                        // onError behavior - Log the error
                        String errorMessage = "Error adding employee: " + error.getMessage();
                        Log.e("EmployeeError", errorMessage);
                        callback.onError(errorMessage);
                    }
            );
            requestQueue.add(request);
        } catch (JSONException e) {
            String errorMessage = "Invalid JSON format: " + e.getMessage();
            Log.e("EmployeeError", errorMessage);
            callback.onError(errorMessage);
        }

    }
    public static void updateEmployee(Context context, int id, Employee employee) {
        initQueue(context);
        String url = BASE_URL + "/employees/edit/" + id;
        try {
            JSONObject jsonRequest = new JSONObject(gson.toJson(employee));
            JsonObjectRequest request = new JsonObjectRequest(Request.Method.PUT, url, jsonRequest,
                    response -> {
                        //function for response
                        String message = response.optString("message", "Employee updated successfully");
                        Log.d("EmployeeService", message);
                    },
                    error -> {
                        // error handling
                        String errorMessage = "Error updating employee: " + error.getMessage();
                        Log.e("EmployeeError", errorMessage);
                    }
            );
            requestQueue.add(request);
        } catch (JSONException e) {
            Log.e("EmployeeError", "Invalid JSON format: " + e.getMessage());
        }
    }
    public static void deleteEmployee (Context context,int id){
            initQueue(context);
            String url = BASE_URL + "/employees/delete/" + id;
            StringRequest request = new StringRequest(Request.Method.DELETE, url,
                    response -> {
                        // onSuccess behavior - Log success message
                        Log.d("EmployeeService", "Employee deleted successfully");
                    },
                    error -> {
                        // onError behavior - Log the error
                        Log.e("EmployeeError", "Error deleting employee: " + error.getMessage());
                    });
            requestQueue.add(request);
        }

    public interface EmployeeCallback {
        void onSuccess(List<Employee> employees); //Handle a list of employees
        void onSuccess(Employee employee); // Handle a single employee
        void onSuccess(String message); // Called when the request is successful
        void onError(String errorMessage); // Called when the request fails
        void onError(Exception error);
    }
}