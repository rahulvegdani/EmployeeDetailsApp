package com.example.employeedetailsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView employeeListView;
    ArrayList<Employee> employeeList;
    ArrayList<String> employeeNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        employeeListView = findViewById(R.id.employeeListView);

        employeeList = new ArrayList<>();
        employeeNames = new ArrayList<>();

        employeeListView.setEmptyView(null);

        loadEmployees();
    }

    private void loadEmployees() {

        Toast.makeText(this, "Loading employees...",
                Toast.LENGTH_SHORT).show();

        EmployeeRepository.fetchEmployees(new EmployeeRepository.EmployeeCallback() {

            @Override
            public void onSuccess(ArrayList<Employee> employees) {

                runOnUiThread(() -> {

                    employeeList.clear();
                    employeeNames.clear();

                    employeeList.addAll(employees);

                    for (Employee employee : employees) {
                        employeeNames.add(employee.getName());
                    }

                    ArrayAdapter<String> adapter =
                            new ArrayAdapter<>(
                                    MainActivity.this,
                                    android.R.layout.simple_list_item_1,
                                    employeeNames
                            );

                    employeeListView.setAdapter(adapter);


                    employeeListView.setOnItemClickListener((parent, view, position, id) -> {

                        Employee selectedEmployee = employeeList.get(position);

                        Intent intent = new Intent(
                                MainActivity.this,
                                EmployeeDetailsActivity.class
                        );

                        intent.putExtra("employee_name", selectedEmployee.getName());
                        intent.putExtra("employee_age", selectedEmployee.getAge());
                        intent.putExtra("employee_salary", selectedEmployee.getSalary());

                        startActivity(intent);
                    });

                });
            }

            @Override
            public void onError(String message) {

                runOnUiThread(() -> {

                    Toast.makeText(
                            MainActivity.this,
                            message,
                            Toast.LENGTH_LONG
                    ).show();

                });
            }
        });
    }
}
