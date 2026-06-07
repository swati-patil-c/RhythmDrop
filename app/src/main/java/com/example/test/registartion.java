package com.example.test;

public class registartion {
    private String username;
    private String reg_username;
    private String reg_password;
    private String reg_firstName;
    private String reg_lastName;
    private String reg_email;
    private String reg_confirmemail;
    registartion()
    {
        this.username = "";
        this.reg_username = "";
        this.reg_password = "";
        this.reg_firstName = "";
        this.reg_lastName = "";
        this.reg_email = "";
        this.reg_confirmemail = "";
    }
    public void set_UserName(String L_UserName)
     {
         this.username= L_UserName;
     }
    public  void set_password(String L_Password)
    {
        this.reg_password= L_Password;
    }
    public void set_FirstName(String L_FirstName)
    {
        this.reg_firstName= L_FirstName;
    }
    public void set_lastName(String L_LastName)
    {
        this.reg_lastName= L_LastName;
    }
    public void set_Email(String L_Email)
    {
        this.reg_email= L_Email;
    }
    public void set_ConfirmEmail(String L_ConfirmEmail)
    {
        this.reg_confirmemail= L_ConfirmEmail;
    }

    public String Get_UserName()
    {
        return this.username;
    }
    public String Get_RUserName()
    {
        return this.reg_username;
    }
    public String Get_Password()
    {
        return this.reg_password;
    }
    public String Get_FirstName()
    {
        return this.reg_firstName;
    }
    public String Get_LastName()
    {
        return this.reg_lastName;
    }
    public String Get_Email()
    {
        return this.reg_email;
    }
    public String Get_Confirmemail()
    {
        return this.reg_confirmemail;
    }

}
