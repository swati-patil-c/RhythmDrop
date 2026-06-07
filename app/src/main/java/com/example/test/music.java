package com.example.test;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.AssetManager;
import android.util.TypedValue;
import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.UUID;

import com.airbnb.lottie.LottieAnimationView;
import com.example.test.ui.BeatsData;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;


public class music extends AppCompatActivity implements ChangeListner {
    DeviceCon dc = new DeviceCon();
    Button  save, start;

    //private MediaPlayer mediaPlayer;
    private int audioDataInt;
    private LottieAnimationView lottieAnimationView;
    private ProgressBar progressBar;
    private TextView progressText;
    private ScrollView mainContent;
    private int progressStatus = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private BeatsDBHelper beatsDBHelper;
    private ListView beatsListView;
    private ArrayAdapter<String> beatsAdapter;
    private List<String> beatsDisplayList;

    public int samplingRate = 16000;
    public int hop_length = 128;
    // -- Scroll Params --
    public int StartDelay = 900;
    public int SkipSample = 30; // Resolution for display
    public ObjectAnimator ScrollAnimator;

    public ArrayList<Float> amplitudes;
    public int NumSamples;
    public int DurMilli;
    // -- Beats Params --
    public ArrayList<Integer> Beats;

    Thread WorkerThread;
    int counter;
    int x_posn=0;
    int y_posn=0;
    int z_posn=0;
    int p_press=0;
    private static final int BLUETOOTH_PERMISSION_REQUEST_CODE = 1001;
    private static final int ENABLE_BT_REQUEST_CODE = 1002;
    int AudioData_int= 0;
    volatile boolean stopWorker;
    int readBufferPosition;
    OutputStream mmOutputStream;
    InputStream mmInputStream;
    byte[] readBuffer;
    BluetoothSocket mmSocket;
    BluetoothDevice mmDevice;
    private BluetoothAdapter bluetoothAdapter;
    public int datamodel;
    public  boolean flag = false;
    private android.graphics.Color Color;
    int textSize = 30, smallTextSize =150, mediumTextSize = 200;
    private TableLayout mTableLayout;
    int leftRowMargin=0;
    int topRowMargin=0;
    int rightRowMargin=0;
    int bottomRowMargin = 0;
    String []Values =new  String[5];
    TableRow []tr;
    TextView []tv;
    TextView []tv2;
    private LineChart lineChart;
    private LineDataSet lineDataSet;
    private ArrayList<Entry> data;
    private List<String> amplitude;
    private List<String> A_values;
    public WaveformView mWaveformView;
    public Context context;
    public ArrayList<BeatsData> beatsDataList;
    String noteFile = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music);
        mWaveformView = (WaveformView) findViewById(R.id.waveformView);
        lottieAnimationView = findViewById(R.id.lottieAnimationView);
        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);
        progressBar = findViewById(R.id.progressBar);
        progressText = findViewById(R.id.progressText);
        mainContent = findViewById(R.id.mainContent);
        String []columnNames =new  String[5];
        columnNames[0] = "Sensor Name";
        columnNames[1] = "X Value";
        columnNames[2] = "y Value";
        columnNames[3] = "z Value";
        columnNames[4] = "P Value";
        beatsDataList=new ArrayList<BeatsData>();
        Values[0] = "Values";
        Values[1] = "0";
        Values[2] = "0";
        Values[3] = "0";
        Values[4] = "0";
        context = this.getApplicationContext();
        save= findViewById(R.id.btnSave);
        start= findViewById(R.id.btnStart);
        mTableLayout = (TableLayout) findViewById(R.id.sensorTable);
        tr = new TableRow[5];//(this)
        tv = new TextView[5];
        tv2 = new TextView[5];
        for(int i =0; i <  5; i ++) {
            try {
                tr[i]  = new TableRow(this);
                tr[i].setId(i );
                TableLayout.LayoutParams trParams = new
                        TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                        TableLayout.LayoutParams.WRAP_CONTENT);
                trParams.setMargins(leftRowMargin, topRowMargin, rightRowMargin,
                        bottomRowMargin);
                mTableLayout.addView(tr[i], trParams);
                tv[i] = new TextView(this);
                tv[i].setLayoutParams(new
                        TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                        TableRow.LayoutParams.WRAP_CONTENT));
                tv[i].setGravity(Gravity.LEFT);
                tv[i].setPadding(5, 10, 0, 10);

                tv[i].setBackgroundColor(Color.parseColor("#ffffff"));
                tv[i].setText(columnNames[i]);
                tv[i].setTextColor(Color.parseColor("#000000"));
                tv[i].setTextSize(TypedValue.COMPLEX_UNIT_PX, textSize);
                tr[i].addView(tv[i]);

                tv2[i] = new TextView(this);
                tv2[i].setLayoutParams(new
                        TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                        TableRow.LayoutParams.WRAP_CONTENT));
                tv2[i].setGravity(Gravity.LEFT);
                tv2[i].setPadding(5, 10, 0, 10);

                tv2[i].setBackgroundColor(Color.parseColor("#ffffff"));
                tv2[i].setText(Values[i]);
                tv2[i].setTextColor(Color.parseColor("#000000"));
                tv2[i].setTextSize(TypedValue.COMPLEX_UNIT_PX, textSize);

                tr[i].addView(tv2[i]);
            }
            catch (Exception e)
            {
                throw e;
            }

        }
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth is not supported on this device", Toast.LENGTH_SHORT).show();

            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.BLUETOOTH_CONNECT},
                        BLUETOOTH_PERMISSION_REQUEST_CODE);
            }

        }

        // Hide content initially
        mainContent.setVisibility(View.GONE);
        startProgressAnimation();

        SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        int audioData = sharedPreferences.getInt("AUDIO_DATA", 0); // Default value is -1


        // Retrieve Audio Data
        if (savedInstanceState != null) {
            audioDataInt = savedInstanceState.getInt("AUDIO_DATA", 0);
        } else {
            audioDataInt = getIntent().getIntExtra("AUDIO_DATA", 0);
        }

        Log.d("Music", "Received AudioData_int: " + audioDataInt);

        if (audioDataInt != 0) {
            playNote(audioDataInt);
        } else {
            Log.e("Music", "No valid AudioData_int received!");
        }

        btnStart.setOnClickListener(v -> {
            //if (audioDataInt != 0) {
            flag = true;
            //playNote(audioDataInt);
            lottieAnimationView.playAnimation();
            Toast.makeText(this, "Music Started", Toast.LENGTH_SHORT).show();
            // } else {
            //   Log.e("Music", "No valid AudioData_int received!");
            //}
        });

        btnStop.setOnClickListener(v -> {
            flag = false;
            releaseMediaPlayer();
            lottieAnimationView.pauseAnimation();
            Toast.makeText(this, "Music Stopped", Toast.LENGTH_SHORT).show();
        });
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

        }
        Bundle  bundle = getIntent().getExtras();

        String [] DeviceData = Objects.requireNonNull(bundle).getStringArray("DEVICE_DATA");
        String deviceName = null;
        String deviceId = null;
        if (DeviceData != null) {
            deviceName = DeviceData[0];
            deviceId = DeviceData[1];
        }

        if (!(deviceName == null ) && !deviceId.isEmpty()) {
            try {
                BluetoothDevice device = bluetoothAdapter.getRemoteDevice(deviceId);
                Toast.makeText(this, "Connecting to " + device.getName(), Toast.LENGTH_SHORT).show();
                UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"); //Standard SerialPortService ID
                mmSocket = device.createRfcommSocketToServiceRecord(uuid);
                mmSocket.connect();
                mmOutputStream = mmSocket.getOutputStream();
                mmInputStream = mmSocket.getInputStream();
                beginListenForData();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }






    }


    private void startProgressAnimation() {
        new Thread(() -> {
            while (progressStatus < 100) {
                synchronized (this) {
                    progressStatus += 2; // Adjust speed
                }
                handler.post(() -> {
                    progressBar.setProgress(progressStatus);
                    progressText.setText(progressStatus + "%");

                    if (progressStatus >= 100) {
                        mainContent.setVisibility(View.VISIBLE);
                        progressBar.setVisibility(View.GONE);
                        progressText.setVisibility(View.GONE);
                    }
                });

                try {
                    Thread.sleep(50); // Control speed
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    Log.e("Music", "Progress thread interrupted!", e);
                }
            }
        }).start();
    }

    public void playNote(int audioDataInt) {
        noteFile = getMusicFileName(audioDataInt);
        if (noteFile == null) {
            Log.e("Music", "Invalid AudioData_int: " + audioDataInt);
            return;
        }

        Log.d("Music", "Attempting to play: " + noteFile);
        //releaseMediaPlayer();

        try (AssetFileDescriptor afd = getAssets().openFd(noteFile)) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            mediaPlayer.prepare();
            mediaPlayer.setOnCompletionListener(mp -> releaseMediaPlayer());
            mediaPlayer.start();
        }
        catch(IllegalStateException e)
        {
            Log.e("Music", "Failed to play: " + noteFile + " | Error: " + e.getMessage(), e);
        }
        catch (Exception e) {
            Log.e("Music", "Failed to play: " + noteFile + " | Error: " + e.getMessage(), e);
        }

    }

    private String getMusicFileName(int audioDataInt) {
        datamodel = 2;
        String voice_str ="";
        switch (datamodel) {
            case 1:
                switch (audioDataInt) {
                    case 0x00:
                        voice_str = "illu.mp3";
                        break;
                    case 0x01:
                        voice_str = "bells/1ring.wav";
                        break;
                    case 0x02:
                        voice_str = "meow2.mp3";
                        break;
                    case 0x03:
                        voice_str =  "voice/11163__ottsch__s.wav";
                        break;
                    case 0x04:
                        voice_str =  "voice/251693__henriquedesa__uhrm.wav";
                        break;
                    case 0x05:
                        voice_str =  "Mp3/bass1.wav";
                        break;
                    case 0x06:
                        voice_str =  "Samples/clap-slapper.wav";
                        break;
                    case 0x07:
                        voice_str =  "Samples/clap-808.wav";
                        break;
                    case 0x08:
                        voice_str =  "Samples/crash-808.wav";
                        break;
                    case 0x09:
                        voice_str =  "Samples/hihat-plain.wav";
                        break;
                    case 0x0A:
                        voice_str =  "Samples/kick-808.wav";
                        break;
                    case 0x0B:
                        voice_str =  "Samples/kick-big.wav";
                        break;
                    case 0x0C:
                        voice_str =  "Samples/openhat-808.wav";
                        break;
                    case 0x0D:
                        voice_str =  "Samples/perc-808.wav";
                        break;
                    case 0x0E:
                        voice_str =  "Samples/perc-chirpy.wav";
                        break;
                    case 0x0F:
                        voice_str =  "bells/bell-ering.wav";
                        break;

                }
                break;

            case 2:
                switch (audioDataInt) {
                    case 0x00:
                        voice_str =  "piono/1-note-piano-104171.mp3";
                        break;
                    case 0x01:
                        voice_str =  "piono/toy-piano-87353.mp3";
                        break;
                    case 0x02:
                        voice_str =  "piono/c3-95007.mp3";
                        break;
                    case 0x03:
                        voice_str =  "piono/piano125-39616.mp3";
                        break;
                    case 0x04:
                        voice_str =  "piono/sol-101774.mp3";
                        break;
                    case 0x05:
                        voice_str =  "piono/do-80236.mp3";
                        break;
                    case 0x06:
                        voice_str =  "piono/mi-80239.mp3";
                        break;
                    case 0x07:
                        voice_str =  "piono/d6-82020.mp3";
                        break;
                    case 0x08:
                        voice_str =  "piono/piano-g-6200.mp3";
                        break;
                    case 0x09:
                        voice_str =  "piono/d6-82020.mp3";
                        break;
                    case 0x0A:
                        voice_str =  "piono/piano-slide-high-note-to-low-note-31071.mp3";
                        break;
                    case 0x0B:
                        voice_str =  "piono/1-note-piano-104171.mp3";
                        break;
                    case 0x0C:
                        voice_str =  "piono/fa-78409.mp3";
                        break;
                    case 0x0D:
                        voice_str =  "piono/2-notes-octave-guitar-83275.mp3";
                        break;
                    case 0x0E:
                        voice_str =  "piono/piano-pling-73059.mp3";
                        break;
                    case 0x0F:
                        voice_str =  "piono/c6-102822.mp3";
                        break;
                }
                break;
            case 3:
                switch (audioDataInt) {
                    case 0x00:
                        voice_str =  "dropBeat/pop-rock-dry-room-beat-middle-drum-loop-115-bpm-275260.mp3";
                        break;
                    case 0x01:
                        voice_str =  "dropBeat/beat-loop-by-marie-louise-janneman-21287.mp3";
                        break;
                    case 0x02:
                        voice_str =  "dropBeat/typical-trap-loop-140bpm-129880.mp3";
                        break;
                    case 0x03:
                        voice_str =  "dropBeat/synth-bass-drop-impact-14706.mp3";
                        break;

                    case 0x04:
                        voice_str =  "dropBeat/water-drop-pop-sound-effect-28-11509.mp3";
                        break;
                    case 0x05:
                        voice_str =  "dropBeat/beat-bass-297947.mp3";
                        break;
                    case 0x06:
                        voice_str =  "dropBeat/bass-drop-huge-6356.mp3";
                        break;
                    case 0x07:
                        voice_str =  "dropBeat/gated-drop-sound-effect-240900.mp3";
                        break;
                    case 0x08:
                        voice_str =  "dropBeat/block-drop-287678.mp3";
                        break;
                    case 0x09:
                        voice_str =  "dropBeat/drop-sound-effect-240899.mp3";
                        break;
                    case 0x0A:
                        voice_str =  "dropBeat/gated-drop-sound-effect-240900.mp3";
                        break;
                    case 0x0B:
                        voice_str =  "dropBeat/mega-bass-sub-drop-effect-240472.mp3";
                        break;
                    case 0x0C:
                        voice_str =  "dropBeat/modern-soul-drum-loop-hi-hat-snap-2-dry-beat-80-bpm-275273.mp3";
                        break;
                    case 0x0D:
                        voice_str =  "dropBeat/cool-drum-beat-loop-109650.mp3";
                        break;
                    case 0x0E:
                        voice_str =  "dropBeat/hip-hop-drum-loop-kick-and-snare-beat-102-bpm-265602.mp3";
                        break;
                    case 0x0F:
                        voice_str =  "dropBeat/classic-afro-beat-drum-loop-100bpm-west-tunes-242735.mp3";
                        break;

                }
                break;


        }
        return voice_str;
    }



    private void releaseMediaPlayer() {
        /*if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }*/
    }

    @Override
    protected void onStop() {
        super.onStop();
        releaseMediaPlayer();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null); // Prevent memory leaks
        releaseMediaPlayer();
    }



    @Override
    public void sendData(String str) {
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() {
            @Override
            public void run() {
                Log.e("Music", "Failed to play: ");
            }
        });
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

                                int PacketDataInt = (int)(packetBytes[2] << 24)& 0xff000000;
                                PacketDataInt |= (int)(packetBytes[3] << 16)& 0x00ff0000;
                                PacketDataInt |= (int)(packetBytes[4] << 8)& 0x0000ff00;
                                PacketDataInt |= (int)(packetBytes[5] & 0x000000ff);
                                BeatsData  beatData = new BeatsData();
                                beatData.setPacketData(PacketDataInt);
                                beatData.setMusicMode(datamodel);
                                beatsDataList.add(beatData);
                                DBHandler dbHandler = new DBHandler(context);
                                dbHandler.insertMusicData(String.valueOf(PacketDataInt));

                                x_posn = (int)((packetBytes[2] << 8) & 0xff00);
                                x_posn |= (int) (packetBytes[3] & 0x00ff);

                                y_posn = (int)((packetBytes[4] << 8) & 0xff00);
                                y_posn |= (int) (packetBytes[5] & 0x00ff);

                                z_posn = (int)((packetBytes[6] << 8) & 0xff00);
                                z_posn |= (int) (packetBytes[7] & 0x00ff);

                                p_press = (int)((packetBytes[8] << 8) & 0xff00);
                                p_press |= (int) (packetBytes[9] & 0x00ff);
                                if(x_posn >250)
                                {
                                    AudioData_int = 0x01;
                                }
                                if((x_posn <250)&&(x_posn > 190))
                                {
                                    AudioData_int = 0x02;
                                }
                                if(y_posn >250)
                                {
                                    AudioData_int |= 0x04;
                                }
                                if((y_posn <250) && (y_posn >190))
                                {
                                    AudioData_int |= 0x08;
                                }
                                if(z_posn >250)
                                {
                                    AudioData_int |= 0x01;
                                }
                                if((z_posn < 250) && (z_posn > 190))
                                {
                                    AudioData_int |= 0x02;
                                }
                                if(p_press >250)
                                {
                                    AudioData_int |= 0x40;
                                }

                                if (flag) {
                                    Values[1] = String.valueOf(x_posn);
                                    Values[2] = String.valueOf(y_posn);
                                    Values[3] = String.valueOf(z_posn);
                                    Values[4] = String.valueOf(p_press);
                                    Handler handler = new Handler(Looper.getMainLooper());
                                    handler.post(new Runnable() {
                                        @Override
                                        public void run() {
                                            // Update UI elements here
                                            for(int i = 1; i < 5; i++)
                                            {
                                                tv2[i].setText(Values[i]);
                                            }
                                            try {
                                                LoadAudio(mWaveformView);
                                            } catch (IOException e) {
                                                throw new RuntimeException(e);
                                            }
                                            PlotBeatTracks(mWaveformView);
                                        }
                                    });


                                    playNote(AudioData_int);
                                }
                            }
                            Arrays.fill(packetBytes, (byte) 0);
                            // Create a DB helper instance
                            BeatsDBHelper dbHelper = new BeatsDBHelper(getApplicationContext());
                            dbHelper.storeData(datamodel,AudioData_int);




                        }
                    }
                    catch (Exception ex)
                    {
                        ex.printStackTrace();
                        stopWorker = true;
                    }
                }
            }
        });
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), BottomNevigation.class);
                startActivity(intent);
            }
        });
        try {
            WorkerThread.start();
        }
        catch (RuntimeException e)
        {
            throw new RuntimeException();
        }
    }

    public long getLE2(byte[] buffer) {
        long val = buffer[1] & 0xFF;
        val = (val << 8) + (buffer[0] & 0xFF);
        return val;
    }
    public long getLE4(byte[] buffer) {
        long val = buffer[3] & 0xFF;
        val = (val << 8) + (buffer[2] & 0xFF);
        val = (val << 8) + (buffer[1] & 0xFF);
        val = (val << 8) + (buffer[0] & 0xFF);
        return val;
    }
    public ArrayList<Float> readAudio_ArrayList(int  Is)
    {
        ArrayList<Float>WaveOut = new ArrayList<>();
        try{
            AssetManager assetManager =this.getResources().getAssets();
            InputStream inputStream = assetManager.open("ringing-hitting-sink.mp3");//openRawResource(Is);
            int Read;
            byte[] Bytes_tmp = new byte[44];
            Read = inputStream.read(Bytes_tmp,0,Bytes_tmp.length);
            byte [] Bytes = new byte[2];
            long longtmp;
            while(Read != -1)
            {
                Read = inputStream.read(Bytes,0,Bytes.length);
                longtmp = getLE2(Bytes);
                WaveOut.add((float) longtmp);


            }
            inputStream.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        return WaveOut;
    }
    public void dispWave_Canvas(View v) {
        if (mWaveformView != null && amplitudes != null) {
            // mWaveformView.clearAmplitudes(); // Clear previous waveform
            mWaveformView.drawAmplitudes(amplitudes);
            mWaveformView.invalidate(); // Refresh the view
        }
    }

    public void LoadAudio(View v) throws IOException {
        AssetManager assetManager = v.getContext().getAssets();
        ArrayList<Float> amplitudes = new ArrayList<>();

        amplitudes = readAudio_ArrayList(R.raw.illu);

        NumSamples = amplitudes.size();
        DurMilli = NumSamples * 1000 / samplingRate;

        TextView WaveDetails = v.getRootView().findViewById(R.id.WaveformTextView);

        String StringWaves;
        if (!amplitudes.isEmpty()) {
            float max = Collections.max(amplitudes);
            float min = Collections.min(amplitudes);

            StringWaves = "Size=" + amplitudes.size() +
                    "\nDuration=" + amplitudes.size() / samplingRate +
                    "\nMax=" + max +
                    "\nMin=" + min;
        } else {
            StringWaves = "No audio data found.\nSize=0\nDuration=0\nMax=N/A\nMin=N/A";
            Log.e("LoadAudio", "Amplitude list is empty.");
        }

        WaveDetails.setText(StringWaves);
        dispWave_Canvas(v);
    }

    private void ArrayList2File(ArrayList<Integer> arrayList, String TextFile) {
        try {
            FileOutputStream fileOutputStream = openFileOutput(TextFile, this.MODE_PRIVATE);
            ObjectOutputStream out = new ObjectOutputStream(fileOutputStream);
            out.writeObject(arrayList);
            out.close();
            fileOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void PlotBeatTracks(View v){
        Beats = new ArrayList<Integer>();

        /** ------ Get the beats (fake) ------ */
        for (int i=0; i<13; i++){
            Beats.add(30*i);
        }
        /* -- Write in string form to local file  */
        ArrayList2File(Beats, "Beats.txt");

        /** ------ Get the beats ------ */
        // After integrate cpp algo, insert here.

        /** ------ Read the Beats ------ */
        Beats = File2ArrayList("Beats.txt");

        /** ------ Plot Vertical Lines (WaveformView) ------ */
//        mWaveformView.clearBeats();
        mWaveformView.drawBeats(Beats) ;

        /** ------ Write Beat Details -k----- */
        TextView BeatDetails = v.getRootView().findViewById(R.id.BeatTextView);
        String StringBeats = "Number of Beats = " + Beats.size() + "";
        BeatDetails.setText(StringBeats);
        BeatDetails.setTextColor(Color.parseColor("#000000"));
    }
    private ArrayList<Integer> File2ArrayList(String TextFile) {
        ArrayList<Integer> savedArrayList = null;
        try {
            FileInputStream inputStream = openFileInput(TextFile);
            ObjectInputStream in = new ObjectInputStream(inputStream);
            savedArrayList = (ArrayList<Integer>) in.readObject();
            in.close();
            inputStream.close();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return savedArrayList;
    }
}