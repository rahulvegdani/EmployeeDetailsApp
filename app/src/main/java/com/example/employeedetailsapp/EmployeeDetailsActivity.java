
package com.example.employeedetailsapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EmployeeDetailsActivity extends AppCompatActivity {

    TextView nameTextView;
    TextView ageTextView;
    TextView salaryTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_details);

        nameTextView = findViewById(R.id.nameTextView);
        ageTextView = findViewById(R.id.ageTextView);
        salaryTextView = findViewById(R.id.salaryTextView);

        String name = getIntent().getStringExtra("employee_name");
        int age = getIntent().getIntExtra("employee_age", 0);
        int salary = getIntent().getIntExtra("employee_salary", 0);

        nameTextView.setText("Name: " + name);
        ageTextView.setText("Age: " + age);
        salaryTextView.setText("Salary: ₹" + salary);
    }
}
