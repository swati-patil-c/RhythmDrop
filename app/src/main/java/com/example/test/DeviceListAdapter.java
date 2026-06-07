package com.example.test;

import android.Manifest;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class DeviceListAdapter extends ArrayAdapter<BluetoothDevice> {

    private LayoutInflater mLayoutInflater;
    private ArrayList<BluetoothDevice> mDevices;
    private int mViewResourceId;

    public DeviceListAdapter(Context context, int tvResourceId, ArrayList<BluetoothDevice> devices) {
        super(context, tvResourceId, devices);
        this.mDevices = devices;
        mLayoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mViewResourceId = tvResourceId;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = mLayoutInflater.inflate(mViewResourceId, null);

        BluetoothDevice device = mDevices.get(position);

        if (device != null) {
            TextView deviceName = convertView.findViewById(R.id.tvdevicename);
            TextView deviceAddress = convertView.findViewById(R.id.tvdeviceAdd);

            // Check if BLUETOOTH_CONNECT permission is granted
            if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
                // Permission granted - access device name and address
                if (deviceName != null) {
                    deviceName.setText(device.getName() != null ? device.getName() : "Unknown Device");
                }
                if (deviceAddress != null) {
                    deviceAddress.setText(device.getAddress());
                }
            } else {
                // Permission not granted - display default messages
                if (deviceName != null) {
                    deviceName.setText("Permission required");
                }
                if (deviceAddress != null) {
                    deviceAddress.setText("Permission required");
                }
            }
        }

        return convertView;
    }
}
