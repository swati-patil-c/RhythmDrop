package com.example.test.ui;

public class BeatsData {
    int PacketData;
    int MusicMode;
    void BeatsData()
    {
        PacketData=0;
        MusicMode=0;
    }
    public int getMusicMode()
    {

        return MusicMode;
    }

    public int getPacketData()
    {

        return PacketData;
    }
public void setMusicMode(int mode)
{
    this.MusicMode=mode;
}
public void setPacketData(int packetData)
{
    this.PacketData=packetData;
}
}

