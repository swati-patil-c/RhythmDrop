package com.example.test.ui.profile;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.test.DBHandler;
import com.example.test.R;
import com.example.test.registartion;

public class ProfileFragment extends Fragment {

    private TextView tvUsername, tvPass, tvFirst, tvLname, tvEmail;
    private DBHandler dbHandler;
    private String loggedInUserId;

     private registartion reg;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialize DBHandler
        dbHandler = new DBHandler(getContext());

        // Get the logged-in username from SharedPreferences
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("username", null);


       /* if (loggedInUsername != null) {
            Toast.makeText(getContext(), "Logged in as: " + loggedInUsername, Toast.LENGTH_SHORT).show();
            loadUserData();  // Load user data if username exists
        } else {
            Toast.makeText(getContext(), "No user logged in!", Toast.LENGTH_SHORT).show();
        }*/


        tvUsername = view.findViewById(R.id.tv_username);
        tvPass = view.findViewById(R.id.tv_pass);
        tvFirst = view.findViewById(R.id.tv_first);
        tvLname = view.findViewById(R.id.tv_lname);
        tvEmail = view.findViewById(R.id.tv_email);
        loadUserData();
          /*if (loggedInUsername != null) {
            loadUserData();
        } else {
            Toast.makeText(getContext(), "No user logged in", Toast.LENGTH_SHORT).show();
        }*/


        return view;
    }

    private void loadUserData() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
        String loggedInUsername = sharedPreferences.getString("loggedInUsername", null);

       /* if (loggedInUsername == null) {
            Toast.makeText(getContext(), "No user logged in", Toast.LENGTH_SHORT).show();
            return;
        }*/

        Toast.makeText(getContext(), "Fetching data for: " + loggedInUsername, Toast.LENGTH_SHORT).show();

        try {
            reg = dbHandler.getUserDetails(loggedInUsername);


            tvUsername.setText("Username: " + reg.Get_UserName());
            tvPass.setText("Password: " + reg.Get_Password());
            tvFirst.setText("First Name: " + reg.Get_FirstName());
            tvLname.setText("Last Name: " + reg.Get_LastName());
            tvEmail.setText("Email: " + reg.Get_Email());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }





}
