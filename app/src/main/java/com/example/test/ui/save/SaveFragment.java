package com.example.test.ui.save;
import android.media.MediaPlayer;
import android.content.res.AssetFileDescriptor;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.test.BeatsDBHelper;
import com.example.test.MusicData;
import com.example.test.databinding.FragmentSaveBinding;
import com.example.test.ui.BeatsData;

import java.util.ArrayList;
import java.util.Objects;

import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
public class SaveFragment extends Fragment {
    private volatile boolean _continue;
    private FragmentSaveBinding binding;
    private BeatsDBHelper dbHelper;
    public ArrayList<BeatsData> beatsdatalist;
    private AudioTrack audioTrack;
    private boolean isPlaying = false;
    MusicData musicData;
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSaveBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        beatsdatalist = new ArrayList<BeatsData>();
        dbHelper = new BeatsDBHelper(requireContext());
        musicData = new MusicData();
        // Load beats from database
        ArrayList<BeatsDBHelper.BeatsData> beatsData = dbHelper.getAllBeatsData();
        ArrayList<String> beatStrings = new ArrayList<>();

        for (int i = 0; i < beatsData.size(); i++) {
            beatStrings.add("Beat " + (i + 1) + " (Mode: " + beatsData.get(i).getDataMode() + ")");
            BeatsData beatsData1 = new BeatsData();
            beatsData1.setMusicMode(beatsData.get(i).getDataMode());
            beatsData1.setPacketData(beatsData.get(i).getAudioData());
            beatsdatalist.add(beatsData1);
        }

        ListView listView = binding.listView;
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                beatStrings
        );

        listView.setAdapter(adapter);

        // ListView item click for playback
        listView.setOnItemClickListener((parent, view, position, id) -> {
            if (isPlaying) {
                stopPlayback();
            } else {
                startPlayback(beatsData.get(position));
            }
        });


        Button play = binding.play;
        play.setOnClickListener(v -> {
            for(BeatsData L_beatData : beatsdatalist)
            {
                while(_continue) {
                    ;
                }
                _continue = true;
                musicData.setDatamodel(L_beatData.getMusicMode());
                 playNote(L_beatData.getPacketData());
            }


        });

        return root;
    }

    public void playNote(int audioDataInt) {

        String noteFile = musicData.getMusicFileName(audioDataInt);
        if (noteFile == null) {
            Log.e("Music", "Invalid AudioData_int: " + audioDataInt);
            return;
        }

        Log.d("Music", "Attempting to play: " + noteFile);
        //releaseMediaPlayer();

        try (AssetFileDescriptor afd= this.requireContext().getAssets().openFd(noteFile)) {


            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            mediaPlayer.prepare();
            mediaPlayer.setOnCompletionListener(mp-> releaseMediaPlayer());
            //mediaPlayer.setOnCompletionListener(mp -> releaseMediaPlayer());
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

public void releaseMediaPlayer()
{
    _continue =false;
}

    private void startPlayback(BeatsDBHelper.BeatsData beat) {
        stopPlayback(); // Stop any existing playback

        // Convert the beat data to audio samples
        short[] samples = generateSamples(beat);

        // Create AudioTrack
        audioTrack = new AudioTrack(
                AudioManager.STREAM_MUSIC,
                44100, // Sample rate
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                samples.length * 2, // Buffer size in bytes
                AudioTrack.MODE_STATIC);

        // Write samples and play
        audioTrack.write(samples, 0, samples.length);
        audioTrack.play();
        isPlaying = true;
    }

    private void stopPlayback() {
        if (audioTrack != null) {
            audioTrack.stop();
            audioTrack.release();
            audioTrack = null;
        }
        isPlaying = false;
    }

    private short[] generateSamples(BeatsDBHelper.BeatsData beat) {
        // Simple tone generation based on beat data
        int duration = 500; // milliseconds
        int sampleRate = 44100;
        int numSamples = duration * sampleRate / 1000;
        short[] samples = new short[numSamples];

        // Frequency based on data mode (scaled to audible range)
        double freq = 220 + (beat.getDataMode() % 15) * 110;
        // Volume based on audio data
        double volume = 0.5 * (beat.getAudioData() / 100.0);

        for (int i = 0; i < numSamples; i++) {
            double t = i / (double) sampleRate;
            samples[i] = (short) (Short.MAX_VALUE * volume * Math.sin(2 * Math.PI * freq * t));
        }

        return samples;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopPlayback();
        if (dbHelper != null) {
            dbHelper.close();
        }
        binding = null;
    }

}