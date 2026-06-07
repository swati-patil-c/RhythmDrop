package com.example.test;
public class MusicData {
     public int datamodel;
   public  void MusicData()
    {
        this.datamodel = 0;
    }
    public void setDatamodel(int datamodel)
    {
        this.datamodel = datamodel;
    }
    public  String getMusicFileName(int audioDataInt) {
        datamodel = 3;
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

}
