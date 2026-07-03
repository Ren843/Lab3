package com.example.lab3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Note note1 = new Note();
        Note note2 = new Note();
        User user1 = new User();
        User user2 = new User();

        note1.title = "Ren Lab3";
        note1.content = "design diagram";
        note1.createdDate = "030726";
        note1.getSummery();

        note2.title = "2Ren";
        note2.content = "Ren";
        note2.createdDate = "9999";
        note2.getSummery();

        user1.userid = 1;
        user1.username = "Uren";
        user1.password = "Aad123";
        user1.notes.add(note1);
        user1.login("Aad123","Ren");
        user1.addNote(note2);
        user1.deleteNote(note1);

        user2.userid = 2;
        user2.username = "Rin";
        user2.password = "Ad123";
        user2.notes.add(note1);
        user2.login("Ad123","Rin");
        user2.addNote(note2);
        user2.deleteNote(note1);


    }
}