
package com.example.employeedetailsapp;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class EmployeeRepository {

    private static final String API_URL =
            "https://aamras.com/dummy/EmployeeDetails.json";

    public interface EmployeeCallback {
        void onSuccess(ArrayList<Employee> employees);
        void onError(String message);
    }

    public static void fetchEmployees(EmployeeCallback callback) {

        new Thread(() -> {

            HttpURLConnection connection = null;

            try {
                URL url = new URL(API_URL);
                connection = (HttpURLConnection) url.openConnection();

                connection.setRequestMethod("GET");
                connection.setConnectTimeout(15000);
                connection.setReadTimeout(15000);

                int responseCode = connection.getResponseCode();

                if (responseCode != HttpURLConnection.HTTP_OK) {
                    throw new Exception("Server error: " + responseCode);
                }

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );

                StringBuilder jsonResponse = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    jsonResponse.append(line);
                }

                reader.close();

                JSONObject root = new JSONObject(jsonResponse.toString());
                JSONArray employeesArray = root.getJSONArray("employees");

                ArrayList<Employee> employees = new ArrayList<>();

                for (int i = 0; i < employeesArray.length(); i++) {

                    JSONObject object = employeesArray.getJSONObject(i);

                    String name = object.getString("name");
                    int age = object.getInt("age");
                    int salary = object.getInt("salary");

                    employees.add(new Employee(name, age, salary));
                }

                callback.onSuccess(employees);

            } catch (Exception e) {

                callback.onError("Unable to load employees: "
                        + e.getMessage());

            } finally {

                if (connection != null) {
                    connection.disconnect();
                }
            }

        }).start();
    }
}
