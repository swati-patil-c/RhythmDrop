package com.example.test;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    EditText username, log_password, reg_username, reg_password,
            reg_firstName, reg_lastName, reg_email, reg_confirmemail;
    Button login, signUp, reg_register;
    TextInputLayout txtInLayoutUsername, txtInLayoutPassword, txtInLayoutRegPassword;
    CheckBox rememberMe;
    DBHandler dbHandler = new DBHandler(MainActivity.this);
    AcceptThread AcceptThread;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        log_password = findViewById(R.id.log_password);
        login = findViewById(R.id.login);
        signUp = findViewById(R.id.signUp);
        txtInLayoutUsername = findViewById(R.id.txtInLayoutUsername);
        txtInLayoutPassword = findViewById(R.id.txtInLayoutPassword);
        rememberMe = findViewById(R.id.rememberMe);

        // Login Button Click Logic
        ClickLogin();

        // SignUp Button Click Logic
        signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ClickSignUp();
            }
        });
    }

    private void ClickLogin() {
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean isValid = true;

                // Validate username
                if (username.getText().toString().trim().isEmpty()) {
                    Snackbar snackbar = Snackbar.make(view, "Please fill out these fields",
                            Snackbar.LENGTH_LONG);
                    snackbar.getView().setBackgroundColor(getResources().getColor(R.color.black));
                    snackbar.show();
                    txtInLayoutUsername.setError("Username should not be empty");
                    isValid = false;
                }


                // Validate password
                if (log_password.getText().toString().trim().isEmpty()) {
                    Snackbar snackbar = Snackbar.make(view, "Please fill out these fields",
                            Snackbar.LENGTH_LONG);
                    snackbar.getView().setBackgroundColor(getResources().getColor(R.color.black));
                    snackbar.show();
                    txtInLayoutPassword.setError("Password should not be empty");
                    isValid = false;
                }

                if (isValid) {
                    // Proceed with login (add authentication logic here)

                   boolean l_success_result = dbHandler.check_login(username.getText().toString(),log_password.getText().toString());
                   if(l_success_result)
                   {
                       Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                       Intent intent = new Intent(MainActivity.this, DeviceCon.class);
                       startActivity(intent);
                   }
                   else {
                       Toast.makeText(MainActivity.this, "Login Failed", Toast.LENGTH_SHORT).show();
                   }
                    //dbHandler.addUser(username.getText().toString(),log_password.getText().toString(),reg_username.getText().toString(),reg_password.getText().toString(),reg_firstName.getText().toString(),reg_lastName.getText().toString(),reg_email.getText().toString(),reg_confirmemail.getText().toString());
                }
            }
        });
    }

    private void ClickSignUp() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.register, null);
        dialog.setView(dialogView);

        // Initialize all registration fields after inflating the layout
        reg_register = dialogView.findViewById(R.id.reg_register);
        reg_username = dialogView.findViewById(R.id.reg_username);
        reg_password = dialogView.findViewById(R.id.reg_password);
        reg_firstName = dialogView.findViewById(R.id.reg_firstName);
        reg_lastName = dialogView.findViewById(R.id.reg_lastName);
        reg_email = dialogView.findViewById(R.id.reg_email);
        reg_confirmemail = dialogView.findViewById(R.id.reg_confirmemail);

        reg_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean isValid = true;

                // Validate registration fields
                if (reg_username.getText().toString().trim().isEmpty()) {
                    reg_username.setError("Please fill out this field");
                    isValid = false;
                }
                if (reg_password.getText().toString().trim().isEmpty()) {
                    reg_password.setError("Please fill out this field");
                    isValid = false;
                }
                if (reg_firstName.getText().toString().trim().isEmpty()) {
                    reg_firstName.setError("Please fill out this field");
                    isValid = false;
                }
                if (reg_lastName.getText().toString().trim().isEmpty()) {
                    reg_lastName.setError("Please fill out this field");
                    isValid = false;
                }
                if (reg_email.getText().toString().trim().isEmpty()) {
                    reg_email.setError("Please fill out this field");
                    isValid = false;
                }
                if (reg_confirmemail.getText().toString().trim().isEmpty()) {
                    reg_confirmemail.setError("Please fill out this field");
                    isValid = false;
                } else if (!reg_email.getText().toString().equals(reg_confirmemail.getText().toString())) {
                    reg_confirmemail.setError("Emails do not match");
                    isValid = false;
                }

                if (isValid) {

                    registartion currentRegistration = new registartion();
                    currentRegistration.set_UserName(reg_username.getText().toString());
                    currentRegistration.set_password(reg_password.getText().toString());
                    currentRegistration.set_FirstName(reg_firstName.getText().toString());
                    currentRegistration.set_lastName(reg_lastName.getText().toString());
                    currentRegistration.set_Email(reg_email.getText().toString());
                    currentRegistration.set_ConfirmEmail(reg_confirmemail.getText().toString());

                    // Proceed with registration logic
                    boolean L_Result_Bl = dbHandler.addUser(currentRegistration);
                    if (L_Result_Bl) {
                        Toast.makeText(MainActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();

                    } else {
                        Toast.makeText(MainActivity.this, "!Oops, There is an Error While processing the data", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        dialog.show();
    }

}
