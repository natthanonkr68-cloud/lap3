package com.example.lap3;

import android.os.Bundle;
import android.provider.ContactsContract;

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
        note note1 = new note();
        note note2 = new note();
        user user1 = new user();

        note1.title = "Do Lab3";
        note1.content = "design diagram,create and object";
        note1.createdDate = "3 July 2016";
        note1.getSummary();

        note2.title = "Do Lab3";
        note2.content = "design diagram,create and object";
        note2.createdDate = "3 July 2016";
        note2.getSummary();

        user1.id="1";
        user1.username="F";
        user1.email="H";
        user1.password="R";
        user1.login();


    }
}