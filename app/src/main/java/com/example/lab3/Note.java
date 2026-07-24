package com.example.lab3;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public abstract class Note {
    //Attributes
   private String title;
   private String content;
   private Date Date;

public Note(String title, String content){
    this.title = title;
    this.content = content;
    this.Date = new Date();
}
    public String getTitle(){
    return title;
}
    public void setTitle(String title){
        this.title = title;
    }
    public String getContent(){
    return content;
    }
    public void setContent(String content){
        this.content = content;
    }
    public Date getDate(){
        return Date;
    }
    public void setDate(Date createdDate){
        this.Date = createdDate;
    }

    public String formatDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return sdf.format(Date);
    }
    abstract String getSummary();
}

