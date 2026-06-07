package com.example.test.ui.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.test.R;

public class SettingFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_setting, container, false);

        // Initialize Spinners
        Spinner spinnerBaudRate = view.findViewById(R.id.spinnerBaudRate);
        Spinner spinnerDataBits = view.findViewById(R.id.spinnerDataBits);
        Spinner spinnerParity = view.findViewById(R.id.spinnerParity);
        Spinner spinnerStopBits = view.findViewById(R.id.spinnerStopBits);

        // Set Adapters for Spinners
        setSpinnerItems(spinnerBaudRate, R.array.baud_rate_options);
        setSpinnerItems(spinnerDataBits, R.array.data_bits_options);
        setSpinnerItems(spinnerParity, R.array.parity_options);
        setSpinnerItems(spinnerStopBits, R.array.stop_bits_options);

        return view;
    }

    // Helper method to set Spinner items
    private void setSpinnerItems(Spinner spinner, int arrayResId) {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(), arrayResId, android.R.layout.simple_spinner_dropdown_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
}
