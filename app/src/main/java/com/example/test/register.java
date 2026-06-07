package com.example.test;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class register extends AppCompatActivity {

    EditText reg_username, reg_password, reg_firstName, reg_lastName, reg_email, reg_confirmemail;
    Button reg_register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);

        // Initialize views
        reg_username = findViewById(R.id.reg_username);
        reg_password = findViewById(R.id.reg_password);
        reg_firstName = findViewById(R.id.reg_firstName);
        reg_lastName = findViewById(R.id.reg_lastName);
        reg_email = findViewById(R.id.reg_email);
        reg_confirmemail = findViewById(R.id.reg_confirmemail);
        reg_register = findViewById(R.id.reg_register);

        // Set OnClickListener for the Register button
        reg_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validate registration fields
                if (reg_username.getText().toString().trim().isEmpty()) {
                    reg_username.setError("Please fill out this field");
                } else if (reg_password.getText().toString().trim().isEmpty()) {
                    reg_password.setError("Please fill out this field");
                } else if (reg_email.getText().toString().trim().isEmpty()) {
                    reg_email.setError("Please fill out this field");
                } else if (!reg_email.getText().toString().equals(reg_confirmemail.getText().toString())) {
                    reg_confirmemail.setError("Emails do not match");
                } else {
                    // Proceed with registration logic (e.g., save data to database or call API)
                    Toast.makeText(register.this, "Registration Success", Toast.LENGTH_SHORT).show();
                    finish(); // Close the registration screen after success
                }
            }
        });
    }
}
