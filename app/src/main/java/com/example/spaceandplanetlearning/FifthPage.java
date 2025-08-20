package com.example.spaceandplanetlearning;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FifthPage extends AppCompatActivity {
    String[] level1Questions = {
            "What is the closest planet to the Sun?",
            "Which planet is known as the 'Red Planet'?",
            "What is the name of the Earth's natural satellite?",
            "Which planet is famous for its large, visible rings?",
            "What is the name of the galaxy that contains Earth?"
    };
    String[] level2Questions = {
            "Which planet has the most moons?",
            "What is the largest planet in our solar system?",
            "What is the main source of energy for the Earth?",
            "How long does it take for Earth to orbit the Sun?",
            "What is the name of the spacecraft that first landed on the Moon?"
    };
    String[] level3Questions = {
            "What is the largest moon of Saturn?",
            "Which planet is known as the 'Morning Star' or 'Evening Star'?",
            "What type of star is the Sun?",
            "Which of these planets has the longest day?",
            "Which spacecraft first carried humans to the Moon?"
    };

    String[][] level1Options = {
            {"Earth", "Venus", "Mercury", "Mars"},
            {"Venus", "Mars", "Earth", "Jupiter"},
            {"Phobos", "Europa", "The Moon", "Titan"},
            {"Saturn", "Uranus", "Neptune", "Jupiter"},
            {"Andromeda", "Milky Way", "Black Eye", "Sombrero"}
    };

    String[][] level2Options = {
            {"Saturn", "Jupiter", "Mars", "Neptune"},
            {"Earth", "Jupiter", "Saturn", "Uranus"},
            {"The Sun", "The Moon", "Stars", "Wind"},
            {"24 hours", "365 days", "12 months", "1 week"},
            {"Voyager", "Apollo 11", "Hubble", "Mars Rover"}
    };

    String[][] level3Options = {
            {"Europa", "Titan", "Ganymede", "Callisto"},
            {"Venus", "Mercury", "Mars", "Saturn"},
            {"White dwarf", "Yellow dwarf", "Red giant", "Neutron star"},
            {"Venus", "Mars", "Earth", "Jupiter"},
            {"Apollo 11", "Hubble", "Voyager", "Challenger"}
    };

    String[] level1Answers = {
            "rb3",
            "rb2",
            "rb3",
            "rb1",
            "rb2"
    };

    String[] level2Answers = {
            "rb2",
            "rb2",
            "rb1",
            "rb2",
            "rb2"
    };

    String[] level3Answers = {
            "rb2",
            "rb1",
            "rb2",
            "rb1",
            "rb1"
    };

    int pos = 0;
    RadioGroup rg;
    RadioButton r1, r2, r3, r4;
    TextView queNo, que;
    String level;
    Button check, back,next;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.page_fifth);

        r1 = findViewById(R.id.rb1);
        r2 = findViewById(R.id.rb2);
        r3 = findViewById(R.id.rb3);
        r4 = findViewById(R.id.rb4);
        back = findViewById(R.id.back3);
        check = findViewById(R.id.check);
        next=findViewById(R.id.n);
        next.setOnClickListener(v->{
            pos++;
            if (pos >= getCurrentLevelQuestions().length) {
                pos=0;
               if(level.equals("level 1"))
               {
                level="level 2";
               }
               else if(level.equals("level 2"))
               {
                   level="level 3";
               }
               else
               {
                   completed();
               }
            }
            updateRadio();
        });

        back.setOnClickListener(v -> {
            Intent i = new Intent(FifthPage.this, ForthPage.class);
            startActivity(i);
        });

        check.setOnClickListener(v -> {
            int id = rg.getCheckedRadioButtonId();
            String correctAnswer = getCorrectAnswer();

            if (getSelectedAnswerId(id).equals(correctAnswer)) {
                findViewById(id).setBackgroundColor(getResources().getColor(R.color.green));
                Toast.makeText(FifthPage.this, "Correct answer!", Toast.LENGTH_SHORT).show();
                next.setEnabled(true);
            } else {
                findViewById(id).setBackgroundColor(getResources().getColor(R.color.red));
                Toast.makeText(FifthPage.this, "Incorrect answer! Correct answer: " + correctAnswer, Toast.LENGTH_SHORT).show();
            }
        });

        level = getIntent().getStringExtra("level");
        rg = findViewById(R.id.rg);
        queNo = findViewById(R.id.queno);
        que = findViewById(R.id.que);

        updateRadio();
    }

    public void updateRadio() {
        String question="Question "+(pos + 1);
        queNo.setText(question);

        switch (level) {
            case "level 1":
                que.setText(level1Questions[pos]);
                r1.setText(level1Options[pos][0]);
                r2.setText(level1Options[pos][1]);
                r3.setText(level1Options[pos][2]);
                r4.setText(level1Options[pos][3]);
                break;
            case "level 2":
                que.setText(level2Questions[pos]);
                r1.setText(level2Options[pos][0]);
                r2.setText(level2Options[pos][1]);
                r3.setText(level2Options[pos][2]);
                r4.setText(level2Options[pos][3]);
                break;
            case "level 3":
                que.setText(level3Questions[pos]);
                r1.setText(level3Options[pos][0]);
                r2.setText(level3Options[pos][1]);
                r3.setText(level3Options[pos][2]);
                r4.setText(level3Options[pos][3]);
                break;

        }
        next.setEnabled(false);
        r1.setBackgroundColor(getResources().getColor(R.color.black));
        r2.setBackgroundColor(getResources().getColor(R.color.black));
        r3.setBackgroundColor(getResources().getColor(R.color.black));
        r4.setBackgroundColor(getResources().getColor(R.color.black));
        r1.setChecked(false);
        r2.setChecked(false);
        r3.setChecked(false);
        r4.setChecked(false);
    }

    private String[] getCurrentLevelQuestions() {
        switch (level) {
            case "level 1":
                return level1Questions;
            case "level 2":
                return level2Questions;
            case "level 3":
                return level3Questions;
            default:
                return new String[0];
        }
    }

    private String getCorrectAnswer() {
        switch (level) {
            case "level 1":
                return level1Answers[pos];
            case "level 2":
                return level2Answers[pos];
            case "level 3":
                return level3Answers[pos];
            default:
                return "";
        }
    }
    public void completed()
    {
        LinearLayout ll=new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        Button b=new Button(this);
        b.setText("Back");
        b.setOnClickListener(v->{
            Intent i = new Intent(FifthPage.this, ForthPage.class);
            startActivity(i);
            finish();
        });
        TextView tv=new TextView(this);
        tv.setText("You Completed All Levels ! \n Congratulations!!!!!!!");
        tv.setTextSize(30);
        b.setTextSize(28);
        ll.addView(b);
        ll.addView(tv);
        setContentView(ll);
    }

    public String getSelectedAnswerId(int id) {
        if(id==R.id.rb1)
        {
            return "rb1";
        }
        else if(id==R.id.rb2)
        {
            return "rb2";
        }
        else {
            return  "rb3";
        }
    }
}
