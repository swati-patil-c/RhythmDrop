package com.example.test;

public class UpdateData {
    String appdata;
    private  ChangeListner listner;
    UpdateData(ChangeListner listner)
    {
    this.listner = listner;
    }

    public void setData(String Data)
    {
        this.appdata = Data;
        getData();
    }
    public void getData()
    {
        this.listner.sendData( appdata);
    }
}
