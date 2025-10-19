package com.example.birthdaycard;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText nameInput, messageInput;
    Button showButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        messageInput = findViewById(R.id.messageInput);
        showButton = findViewById(R.id.showButton);

        showButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString();
            String message = messageInput.getText().toString();

            Intent intent = new Intent(MainActivity.this, GreetingActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("message", message);
            startActivity(intent);
        });
    }
}
