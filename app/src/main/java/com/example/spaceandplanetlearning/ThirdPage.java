package com.example.spaceandplanetlearning;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdPage extends AppCompatActivity {
    String name = "", text = "";
    int pos = 0;
    ImageView i;
    TextView n, t;

    MediaPlayer mp;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.page_third);

        i = findViewById(R.id.img);
        n = findViewById(R.id.name);
        t = findViewById(R.id.text);

        pos = getIntent().getIntExtra("msg", 0);
        handle(pos);
        Button listen=findViewById(R.id.listen);
        Button back1 = findViewById(R.id.back1);
        Button back2 = findViewById(R.id.back2);
        Button next = findViewById(R.id.next);
        listen.setOnClickListener(v->{
            if(!mp.isPlaying())
            {
                mp.start();
            }
        });
        back1.setOnClickListener(v -> {
            mp.stop();
            Intent intent = new Intent(ThirdPage.this, SecondPage.class);
            startActivity(intent);

        });

        back2.setOnClickListener(v -> {
            pos--;
            if (pos < 0) {
                pos = 8;
            }
            mp.stop();
            handle(pos);
        });

        next.setOnClickListener(v -> {
            pos++;
            if (pos > 8) {
                pos = 0;
            }
            mp.stop();
            handle(pos);
        });
    }

    public void handle(int data) {
        pos = data;
        switch (data) {
            case 0:
                name = "Sun";
                mp=MediaPlayer.create(this,R.raw.sun);
                i.setImageResource(R.drawable.sun);
                text = "The Sun is the center of our solar system, a massive star composed mostly of hydrogen and helium. Its gravitational pull keeps planets in orbit. Through nuclear fusion, it produces energy, emitting light and heat essential for life on Earth. The Sun's surface temperature is about 5,500°C, and its core reaches up to 15 million°C. It has a lifespan of around 10 billion years and is currently about halfway through its existence.\n" ;
                break;
            case 1:
                name = "Mercury";
                mp=MediaPlayer.create(this,R.raw.mercury);
                i.setImageResource(R.drawable.mercury);
                text = "Mercury is the smallest planet in the solar system and closest to the Sun. With no atmosphere to trap heat, its surface experiences extreme temperature fluctuations, ranging from -180°C at night to 430°C during the day. Mercury has a heavily cratered surface, similar to the Moon. It orbits the Sun in just 88 Earth days and has a very slow rotation, taking 59 Earth days to complete one rotation.";
                break;
            case 2:
                name = "Venus";
                mp=MediaPlayer.create(this,R.raw.venus);
                i.setImageResource(R.drawable.venus);
                text = "Venus is Earth's sister planet due to its similar size, but it has a thick, toxic atmosphere mostly made of carbon dioxide, creating an extreme greenhouse effect. Surface temperatures can reach up to 470°C, hotter than Mercury. Venus has no moons and rotates in the opposite direction to most planets, taking 243 Earth days for one rotation. Its surface is mostly volcanic, with large plains and mountain ranges.";
                break;
            case 3:
                name = "Earth";
                mp=MediaPlayer.create(this,R.raw.earth);
                i.setImageResource(R.drawable.earth);
                text = "Earth is the third planet from the Sun and the only known planet to support life. Its atmosphere contains oxygen and nitrogen, which support diverse ecosystems. Earth’s surface is covered with oceans, landmasses, and polar ice caps. It has a moderate climate, with temperatures averaging around 15°C, allowing for liquid water to exist. Earth has one natural satellite, the Moon, which stabilizes its axial tilt and influences tides.";
                break;
            case 4:
                name = "Mars";
                mp=MediaPlayer.create(this,R.raw.mars);
                i.setImageResource(R.drawable.mars);
                text = "Mars, the \"Red Planet,\" is the fourth planet from the Sun. It has a cold, dry climate, with a thin atmosphere primarily made of carbon dioxide. The planet's red appearance comes from iron oxide (rust) on its surface. Mars has the largest volcano in the solar system, Olympus Mons, and evidence suggests it once had liquid water. Scientists are investigating whether life ever existed on Mars, and it is a target for future human exploration..";
                break;
            case 5:
                name = "Jupiter";
                mp=MediaPlayer.create(this,R.raw.jupiter);
                i.setImageResource(R.drawable.jupiter);
                text = " Jupiter is the largest planet in the solar system, known for its massive size and strong magnetic field. It is a gas giant made mostly of hydrogen and helium. Jupiter’s famous Great Red Spot is a giant storm that has been raging for centuries. It has at least 80 moons, with Ganymede being the largest. Jupiter has a very short day, completing one rotation in just under 10 hours, but its year lasts 12 Earth years.";
                break;
            case 6:
                name = "Saturn";
                mp=MediaPlayer.create(this,R.raw.saturn);
                i.setImageResource(R.drawable.saturn);
                text = "Saturn is the second-largest planet in the solar system and is most famous for its extensive ring system made of ice and rock particles. Like Jupiter, Saturn is a gas giant with a composition of mostly hydrogen and helium. It has over 80 moons, including Titan, which is larger than Mercury. Saturn’s day lasts about 10.7 hours, and it takes about 29.5 Earth years to complete an orbit around the Sun.";
                break;
            case 7:
                name = "Uranus";
                mp=MediaPlayer.create(this,R.raw.uranus);
                i.setImageResource(R.drawable.uranus);
                text = "Uranus is the seventh planet from the Sun and is known for its unique tilt, rotating on its side compared to most planets. This extreme tilt causes extreme seasonal variations. Uranus is an ice giant, composed primarily of water, ammonia, and methane. Its atmosphere is mostly hydrogen and helium. The planet has 27 known moons and a faint ring system. Uranus is pale blue due to methane in its atmosphere, which absorbs red light.";
                break;
            case 8:
                name = "Neptune";
                mp=MediaPlayer.create(this,R.raw.neptune);
                i.setImageResource(R.drawable.neptune);
                text = "Neptune is the eighth and farthest planet from the Sun, known for its deep blue color due to methane in its atmosphere. It is an ice giant, with a composition of hydrogen, helium, and ices like water, ammonia, and methane. Neptune has 14 known moons, with Triton being the largest. The planet is famous for its intense winds, which can reach speeds of over 2,100 kilometers per hour. It has a faint ring system and a strong magnetic field.";
                break;
        }
        change();
    }

    public void change() {
        n.setText(name);
        t.setText(text);
    }
}