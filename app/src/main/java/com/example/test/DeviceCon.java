package com.example.test;

import android.Manifest;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class DeviceCon extends AppCompatActivity {
    private boolean isUpdate = false;
    private ChangeListner listener;
    ImageButton iButton;
    private static final int MY_PERMISSION_ACCESS_COARSE_LOCATION = 11;
    private static final int MY_PERMISSION_ACCESS_FINE_LOCATION = 12;
    private BluetoothAdapter bluetoothAdapter;
    private EditText deviceNameEditText;
    private EditText deviceIdEditText;
    private Switch bluetoothSwitch;
    private Button connectButton;
    Thread WorkerThread;
    volatile boolean stopWorker;
    int readBufferPosition;
    OutputStream mmOutputStream;
    InputStream mmInputStream;
    byte[] readBuffer;
    BluetoothSocket mmSocket;
    BluetoothDevice mmDevice;
    TextView myLabel;
    private BluetoothSocketWrapper bluetoothSocket;
    private BluetoothDevice device;
    private boolean secure;
    private BluetoothAdapter adapter;
    private List<UUID> uuidCandidates;
    private int candidate;
    public Context context;
    MediaPlayer music;
    UpdateData udata;
    int counter;
    int x_posn=0;
    int y_posn=0;
    int z_posn=0;
    int p_press=0;
    private static final int BLUETOOTH_PERMISSION_REQUEST_CODE = 1001;
    private static final int ENABLE_BT_REQUEST_CODE = 1002;
    int AudioData_int= 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_device_con);
        context = this;
        listener = new ChangeListner() {
            @Override
            public void sendData(String str) {

            }
        };
        udata = new UpdateData(listener);


        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        deviceNameEditText = findViewById(R.id.deviceNameEditText);
        deviceIdEditText = findViewById(R.id.deviceIdEditText);
        bluetoothSwitch = findViewById(R.id.bluetoothSwitch);
        connectButton = findViewById(R.id.connectButton);
        iButton = findViewById(R.id.button);




        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth is not supported on this device", Toast.LENGTH_SHORT).show();
            bluetoothSwitch.setEnabled(false);
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.BLUETOOTH_CONNECT},
                        BLUETOOTH_PERMISSION_REQUEST_CODE);
            }
        }


        bluetoothSwitch.setChecked(bluetoothAdapter.isEnabled());

        bluetoothSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked)
            {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
                    if (!bluetoothAdapter.isEnabled()) {
                        Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                        startActivityForResult(enableBtIntent, ENABLE_BT_REQUEST_CODE);
                    } else {
                        // Bluetooth is already enabled, call getBoundedDevices() here
                       // Set<BluetoothDevice> pairedDevices = bluetoothAdapter.getBoundedDevices();
                    }
                    Toast.makeText(this, "Bluetooth Enabled", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Bluetooth permission is required", Toast.LENGTH_SHORT).show();
                    bluetoothSwitch.setChecked(false);
                }
            } else {
                Toast.makeText(this, "Bluetooth Disabled", Toast.LENGTH_SHORT).show();
                if (bluetoothAdapter.isEnabled()) {
                    bluetoothAdapter.disable();
                    Toast.makeText(this, "Bluetooth Disabled", Toast.LENGTH_SHORT).show();
                }
            }
        });

        Set<BluetoothDevice> pairedDevices = bluetoothAdapter.getBondedDevices();
        for (BluetoothDevice device : pairedDevices) {
            String deviceName = device.getName();
            String deviceHardwareAddress = device.getAddress(); // MAC address
        }

        iButton.setOnClickListener(v -> playMusic());
        connectButton.setOnClickListener(v -> {
            if (bluetoothAdapter.isEnabled()) {
                String deviceName = deviceNameEditText.getText().toString();
                String deviceId = deviceIdEditText.getText().toString();
                String []DeviceData = new String[2];
                DeviceData[0] = deviceName;
                DeviceData[1] = deviceId;
                if (!deviceName.isEmpty() && !deviceId.isEmpty()) {
                    BluetoothDevice device = bluetoothAdapter.getRemoteDevice(deviceId);
                    Intent intent = new Intent(context, music.class);
                    intent.putExtra("DEVICE_DATA",DeviceData);
                    startActivity(intent);
                   /* beginListenForData();
                    Toast.makeText(this, "Connecting to " + device.getName(), Toast.LENGTH_SHORT).show();

                    // Code to connect to the device here (you can use BluetoothSocket to connect)

                    // For now, just showing a toast with the device info
                    Toast.makeText(this, "Device Name: " + deviceName + "\nDevice ID: " + deviceId, Toast.LENGTH_SHORT).show();
                    UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"); //Standard SerialPortService ID

                    try {
                        mmSocket = device.createRfcommSocketToServiceRecord(uuid);
                        mmSocket.connect();
                        mmOutputStream = mmSocket.getOutputStream();
                        mmInputStream = mmSocket.getInputStream();


                    }
                    catch (IOException exception)
                    {
                      throw new RuntimeException("Error");
                    }
                    try {
                       // Intent intent = new Intent(this, music.class);
                       // intent.putExtra("AUDIO_DATA", AudioData_int);

                      //  startActivity(intent);


                    } catch (Exception e) {
                        throw new RuntimeException();
                    }*/

                    // myLabel.setText("Bluetooth Opened");
                } else {
                    Toast.makeText(this, "Please enter device name and ID", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Bluetooth is not enabled", Toast.LENGTH_SHORT).show();
            }


        });
    }

    // Define your getBoundedDevices method outside of onCreate()
    private void getBoundedDevices() {
        // Check permission before accessing Bluetooth devices
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
            try {
                Set<BluetoothDevice> pairedDevices = bluetoothAdapter.getBondedDevices();
                if (pairedDevices.size() > 0) {
                    for (BluetoothDevice device : pairedDevices) {
                        // Handle the paired devices here
                        String deviceName = device.getName();
                        String deviceAddress = device.getAddress(); // MAC address
                        Log.d("Bluetooth", "Paired Device: " + deviceName + " - " + deviceAddress);
                    }
                } else {
                    Toast.makeText(this, "No paired Bluetooth devices found", Toast.LENGTH_SHORT).show();
                }
            } catch (SecurityException e) {
                Toast.makeText(this, "Permission denied for accessing Bluetooth devices", Toast.LENGTH_SHORT).show();
                Log.e("Bluetooth", "SecurityException: " + e.getMessage());
            }
        } else {
            Toast.makeText(this, "Bluetooth permission is required to access paired devices", Toast.LENGTH_SHORT).show();
        }
    }


    void beginListenForData()
    {
        final Handler handler = new Handler();
        final byte delimiter = 10; //This is the ASCII code for a newline character
        final byte STX=2;
        final byte ETX=3;

        stopWorker = false;
        readBufferPosition = 0;
        readBuffer = new byte[1024];
        WorkerThread = new Thread(new Runnable()
        {
            public void run()
            {
                while(!Thread.currentThread().isInterrupted() && !stopWorker)
                {
                    try
                    {
                        int bytesAvailable = mmInputStream.available();
                        if(bytesAvailable > 0)
                        {

                            byte[] packetBytes = new byte[bytesAvailable];
                            SystemClock.sleep(100);
                            mmInputStream.read(packetBytes);
                            String mystring = new String(packetBytes, StandardCharsets.UTF_8);
                            CharSequence mysequence  = mystring;

                            if((packetBytes[0]== STX)&&(packetBytes[packetBytes.length-1] == ETX))
                            {
                                x_posn = (int)((packetBytes[2] << 8) & 0xff00);
                                x_posn |= (int) (packetBytes[3] & 0x00ff);

                                y_posn = (int)((packetBytes[4] << 8) & 0xff00);
                                y_posn |= (int) (packetBytes[5] & 0x00ff);

                                z_posn = (int)((packetBytes[6] << 8) & 0xff00);
                                z_posn |= (int) (packetBytes[7] & 0x00ff);

                                p_press = (int)((packetBytes[8] << 8) & 0xff00);
                                p_press |= (int) (packetBytes[9] & 0x00ff);
                                if(x_posn >1000)
                                {
                                    AudioData_int = 0x01;
                                }
                                if(y_posn >1000)
                                {
                                    AudioData_int |= 0x02;
                                }
                                if(z_posn >1000)
                                {
                                    AudioData_int |= 0x04;
                                }
                                if(p_press >1000)
                                {
                                    AudioData_int |= 0x08;
                                }
                                for(int i=0;i<packetBytes.length;i++)
                                {
                                    packetBytes[i]=0;
                                }



                                try {

                                    Intent intent = new Intent(context, music.class);
                                    intent.putExtra("AUDIO_DATA", AudioData_int);
                                    udata.setData("Hello");
                                    //startActivity(intent);

                                    //DeviceCon.this.finish();


                                } catch (Exception e) {
                                    throw new RuntimeException();
                                }

                            }
                            /* for(int i=0;i<bytesAvailable;i++)
                            {
                                byte b = packetBytes[i];
                                if(b == delimiter)
                                {
                                    byte[] encodedBytes = new byte[readBufferPosition];
                                    System.arraycopy(readBuffer, 0, encodedBytes, 0, encodedBytes.length);
                                    final String data = new String(encodedBytes, "US-ASCII");
                                    readBufferPosition = 0;

                                    handler.post(new Runnable()
                                    {
                                        public void run()
                                        {
                                            myLabel.setText(data);
                                        }
                                    });
                                }
                                else
                                {
                                    readBuffer[readBufferPosition++] = b;
                                }
                            }*/
                        }
                    }
                    catch (IOException ex)
                    {
                        stopWorker = true;
                    }
                }
            }
        });

        WorkerThread.start();

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == BLUETOOTH_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Bluetooth permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Bluetooth permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ENABLE_BT_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                Toast.makeText(this, "Bluetooth is now enabled", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Bluetooth enabling failed", Toast.LENGTH_SHORT).show();
            }
        }
    }
    public BluetoothSocketWrapper connect() throws IOException {
        boolean success = false;
        while (selectSocket()) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_COARSE_LOCATION},
                        MY_PERMISSION_ACCESS_COARSE_LOCATION);
            }
            // The ACCESS_FINE_LOCATION is denied, then I request it and manage the result in
            // onRequestPermissionsResult() using the constant MY_PERMISSION_ACCESS_FINE_LOCATION
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this,
                        new String[] { Manifest.permission.ACCESS_FINE_LOCATION },
                        MY_PERMISSION_ACCESS_FINE_LOCATION);
            }

            adapter.cancelDiscovery();

            try {
                bluetoothSocket.connect();
                success = true;
                break;
            } catch (IOException e) {
                //try the fallback
                try {
                    bluetoothSocket = new FallbackBluetoothSocket( this,this, bluetoothSocket.getUnderlyingSocket());
                    Thread.sleep(500);
                    bluetoothSocket.connect();
                    success = true;
                    break;
                } catch (FallbackException e1) {
                    Log.w("BT", "Could not initialize FallbackBluetoothSocket classes.", e);
                } catch (InterruptedException e1) {
                    Log.w("BT", e1.getMessage(), e1);
                } catch (IOException e1) {
                    Log.w("BT", "Fallback failed. Cancelling.", e1);
                }
            }
        }

        if (!success) {
            throw new IOException("Could not connect to device: "+ device.getAddress());
        }

        return bluetoothSocket;
    }

    private boolean selectSocket() throws IOException {
        if (candidate >= uuidCandidates.size()) {
            return false;
        }

        BluetoothSocket tmp;
        UUID uuid = uuidCandidates.get(candidate++);
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_COARSE_LOCATION},
                    MY_PERMISSION_ACCESS_COARSE_LOCATION);
        }
        // The ACCESS_FINE_LOCATION is denied, then I request it and manage the result in
        // onRequestPermissionsResult() using the constant MY_PERMISSION_ACCESS_FINE_LOCATION
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
            ActivityCompat.requestPermissions(this,
                    new String[] { Manifest.permission.ACCESS_FINE_LOCATION },
                    MY_PERMISSION_ACCESS_FINE_LOCATION);
        }


        Log.i("BT", "Attempting to connect to Protocol: "+ uuid);
        if (secure) {

            tmp = device.createRfcommSocketToServiceRecord(uuid);
        } else {
            tmp = device.createInsecureRfcommSocketToServiceRecord(uuid);
        }
        bluetoothSocket = new NativeBluetoothSocket(this,this, tmp);

        return true;
    }

    public static interface BluetoothSocketWrapper {

        InputStream getInputStream() throws IOException;

        OutputStream getOutputStream() throws IOException;

        String getRemoteDeviceName();

        void connect() throws IOException;

        String getRemoteDeviceAddress();

        void close() throws IOException;

        BluetoothSocket getUnderlyingSocket();

    }
    public static class NativeBluetoothSocket implements BluetoothSocketWrapper {
    protected Context context;
    private Activity activity;
        private BluetoothSocket socket;


        public NativeBluetoothSocket(Context context,Activity activity, BluetoothSocket tmp) {
            this.socket = tmp;
            this.context = context;
            this.activity = activity;
        }

        @Override
        public InputStream getInputStream() throws IOException {
            return socket.getInputStream();
        }

        @Override
        public OutputStream getOutputStream() throws IOException {
            return socket.getOutputStream();
        }

        @Override
        public String getRemoteDeviceName() {
            if (ContextCompat.checkSelfPermission(this.context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this.activity,
                        new String[]{Manifest.permission.ACCESS_COARSE_LOCATION},
                        MY_PERMISSION_ACCESS_COARSE_LOCATION);
            }
            // The ACCESS_FINE_LOCATION is denied, then I request it and manage the result in
            // onRequestPermissionsResult() using the constant MY_PERMISSION_ACCESS_FINE_LOCATION
            if (ContextCompat.checkSelfPermission(this.context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this.activity,
                        new String[] { Manifest.permission.ACCESS_FINE_LOCATION },
                        MY_PERMISSION_ACCESS_FINE_LOCATION);
            }


            return socket.getRemoteDevice().getName();
        }

        @Override
        public void connect() throws IOException {
            if (ContextCompat.checkSelfPermission(this.context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this.activity,
                        new String[]{Manifest.permission.ACCESS_COARSE_LOCATION},
                        MY_PERMISSION_ACCESS_COARSE_LOCATION);
            }
            // The ACCESS_FINE_LOCATION is denied, then I request it and manage the result in
            // onRequestPermissionsResult() using the constant MY_PERMISSION_ACCESS_FINE_LOCATION
            if (ContextCompat.checkSelfPermission(this.context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this.activity,
                        new String[] { Manifest.permission.ACCESS_FINE_LOCATION },
                        MY_PERMISSION_ACCESS_FINE_LOCATION);
            }


            socket.connect();
        }

        @Override
        public String getRemoteDeviceAddress() {
            return socket.getRemoteDevice().getAddress();
        }

        @Override
        public void close() throws IOException {
            socket.close();
        }

        @Override
        public BluetoothSocket getUnderlyingSocket() {
            return socket;
        }

    }

    public class FallbackBluetoothSocket extends NativeBluetoothSocket {
protected Context context;
private Activity activity;
        private BluetoothSocket fallbackSocket;

        public FallbackBluetoothSocket(Context context,Activity activity, BluetoothSocket tmp) throws FallbackException {

            super(context,activity, tmp );
            this.context = context;
            this.activity = activity;
            try
            {
                Class<?> clazz = tmp.getRemoteDevice().getClass();
                Class<?>[] paramTypes = new Class<?>[] {Integer.TYPE};
                Method m = clazz.getMethod("createRfcommSocket", paramTypes);
                Object[] params = new Object[] {Integer.valueOf(1)};
                fallbackSocket = (BluetoothSocket) m.invoke(tmp.getRemoteDevice(), params);
            }
            catch (Exception e)
            {
                throw new FallbackException(e);
            }
        }

        @Override
        public InputStream getInputStream() throws IOException {
            return fallbackSocket.getInputStream();
        }

        @Override
        public OutputStream getOutputStream() throws IOException {
            return fallbackSocket.getOutputStream();
        }


        @Override
        public void connect() throws IOException {
            if (ContextCompat.checkSelfPermission(this.context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this.activity,
                        new String[]{Manifest.permission.ACCESS_COARSE_LOCATION},
                        MY_PERMISSION_ACCESS_COARSE_LOCATION);
            }
            // The ACCESS_FINE_LOCATION is denied, then I request it and manage the result in
            // onRequestPermissionsResult() using the constant MY_PERMISSION_ACCESS_FINE_LOCATION
            if (ContextCompat.checkSelfPermission(this.context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(activity,
                        new String[] { Manifest.permission.ACCESS_FINE_LOCATION },
                        MY_PERMISSION_ACCESS_FINE_LOCATION);
            }


            fallbackSocket.connect();
        }


        @Override
        public void close() throws IOException {
            fallbackSocket.close();
        }

    }


    public static class FallbackException extends Exception {

        /**
         *
         */
        private static final long serialVersionUID = 1L;

        public FallbackException(Exception e) {
            super(e);
        }

    }



    private void playMusic() {
        if (music != null) {
            music.release();
            music = null;
        }

        music = new MediaPlayer();
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                music.setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build());
            } else {
                music.setAudioStreamType(AudioManager.STREAM_MUSIC);
            }

            AssetFileDescriptor afd = getAssets().openFd("illu.mp3");
            music.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            afd.close();

            music.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    mp.start();
                }
            });

            music.prepareAsync();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }


}



