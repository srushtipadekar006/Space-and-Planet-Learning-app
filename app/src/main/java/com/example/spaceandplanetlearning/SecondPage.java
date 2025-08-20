package com.example.spaceandplanetlearning;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
public class SecondPage extends AppCompatActivity {
    @Override
    public void onCreate(Bundle b)
    {
        super.onCreate(b);
        setContentView(R.layout.page_second);
        Button sun,mercury,venus,earth,mars,jupiter,saturn,uranus,neptune;
        sun=findViewById(R.id.sun);
        mercury=findViewById(R.id.mercury);
        venus=findViewById(R.id.venus);
        earth=findViewById(R.id.earth);
        mars=findViewById(R.id.mars);
        jupiter=findViewById(R.id.jupiter);
        saturn=findViewById(R.id.saturn);
        neptune=findViewById(R.id.neptune);
        uranus=findViewById(R.id.uranus);
        Button back=findViewById(R.id.back);
        back.setOnClickListener(v->{
            Intent i=new Intent(SecondPage.this,MainActivity.class);
            startActivity(i);
        });
        sun.setOnClickListener(v->
        {
            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",0);
            startActivity(i);
        });
        mercury.setOnClickListener(v->
        {
            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",1);
            startActivity(i);
        });
        venus.setOnClickListener(v->
        {
            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",2);
            startActivity(i);
        });
        earth.setOnClickListener(v->
        {
            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",3);
            startActivity(i);
        });
        mars.setOnClickListener(v->
        {
            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",4);
            startActivity(i);
        });
        jupiter.setOnClickListener(v->
        {
            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",5);
            startActivity(i);
        });
        saturn.setOnClickListener(v->
        {

            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",6);
            startActivity(i);
        });
        uranus.setOnClickListener(v->
        {

            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",7);
            startActivity(i);
        });
        neptune.setOnClickListener(v->
        {
            Intent i=new Intent(SecondPage.this,ThirdPage.class);
            i.putExtra("msg",8);
            startActivity(i);
        });

    }

}
