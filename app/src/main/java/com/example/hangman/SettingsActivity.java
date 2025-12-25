package com.example.hangman;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;

public class SettingsActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_settings);

        EditText word = findViewById(R.id.customWord);
        EditText tries = findViewById(R.id.customTries);
        Button start = findViewById(R.id.startCustom);

        start.setOnClickListener(v -> {
            String w = word.getText().toString().trim();
            String t = tries.getText().toString().trim();

            if (w.isEmpty() || t.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
                return;
            }

            int lives;
            try {
                lives = Integer.parseInt(t);
            } catch (Exception e) {
                Toast.makeText(this, "Неверный формат попыток", Toast.LENGTH_SHORT).show();
                return;
            }

            GameCustom.start(this, w, lives);
        });
    }
}
