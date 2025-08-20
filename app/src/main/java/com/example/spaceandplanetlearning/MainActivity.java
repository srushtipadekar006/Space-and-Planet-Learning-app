package com.example.spaceandplanetlearning;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button b=findViewById(R.id.btn);
        b.setOnClickListener(v-> {
            Intent i = new Intent(MainActivity.this, SecondPage.class);
            startActivity(i);
        });
        Button b2=findViewById(R.id.btn2);
        b2.setOnClickListener(v->{
            Intent i=new Intent(MainActivity.this,ForthPage.class);
            startActivity(i);
        });
    }
}