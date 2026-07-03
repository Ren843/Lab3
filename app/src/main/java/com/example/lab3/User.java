package com.example.lab3;

import java.util.ArrayList;
import java.util.List;

public class User {
    //Attributes
    public int userid;
    public String password;
    public String username;
    public List<Note> notes = new ArrayList<>();


    //Method
    public void login(String password,String username){
        System.out.println(username+password);
    }
    public void addNote(Note note){
        notes.add(note);
    }
    void deleteNote(Note note){
        notes.remove(note);
    }
}