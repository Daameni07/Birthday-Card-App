package com.example.birthdaycard;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class GreetingActivity extends AppCompatActivity {

    TextView greetingText;
    ImageView cakeImage, balloonsImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_greeting);

        // Use IDs from activity_greeting.xml (not filenames)
        greetingText = findViewById(R.id.greetingText);
        cakeImage = findViewById(R.id.cakeImage);
        balloonsImage = findViewById(R.id.balloonsImage);

        // Get data from Intent
        String name = getIntent().getStringExtra("name");
        String message = getIntent().getStringExtra("message");

        if (name == null || name.isEmpty()) {
            name = "Friend";
        }
        if (message == null || message.isEmpty()) {
            message = "Wishing you a joyful birthday!";
        }

        greetingText.setText("🎉 Happy Birthday, " + name + "! 🎂\n" + message);

        // Set images (use drawable resources)
        cakeImage.setImageResource(R.drawable.cake);
        balloonsImage.setImageResource(R.drawable.ballons);
    }
}
