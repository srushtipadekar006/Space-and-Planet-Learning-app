package com.example.spaceandplanetlearning;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ForthPage extends AppCompatActivity {
    @Override
    public void onCreate(Bundle b)
    {

        super.onCreate(b);
        setContentView(R.layout.activity_fourth);
        Button goback=findViewById(R.id.goback);
        goback.setOnClickListener(v->{
            Intent i=new Intent(ForthPage.this, MainActivity.class);
            startActivity(i);
        });
        Button l1,l2,l3;
        l1=findViewById(R.id.l1);
        l2=findViewById(R.id.l2);
        l3=findViewById(R.id.l3);
        l1.setOnClickListener(v->{
            Intent i=new Intent(ForthPage.this, FifthPage.class);
            i.putExtra("level","level 1");
            startActivity(i);
        });
        l2.setOnClickListener(v->{
            Intent i=new Intent(ForthPage.this, FifthPage.class);
            i.putExtra("level","level 2");
            startActivity(i);
        });
        l3.setOnClickListener(v->{

            Intent i=new Intent(ForthPage.this, FifthPage.class);
            i.putExtra("level","level 3");
            startActivity(i);
        });

    }

}
