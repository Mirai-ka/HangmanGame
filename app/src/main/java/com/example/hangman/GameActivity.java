package com.example.hangman;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import java.util.*;

public class GameActivity extends Activity {

    String[] words = {"android", "java", "hangman", "activity"};
    String word;
    char[] progress;
    int lives = 6;

    // неправильные буквы
    StringBuilder wrongLetters = new StringBuilder();

    // Стадии виселицы
    int[] hangmanStages = {
            R.drawable.hangman_0,
            R.drawable.hangman_1,
            R.drawable.hangman_2,
            R.drawable.hangman_3,
            R.drawable.hangman_4,
            R.drawable.hangman_5,
            R.drawable.hangman_6
    };

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_game);

        word = words[new Random().nextInt(words.length)];
        progress = new char[word.length()];
        Arrays.fill(progress, '_');

        updateUI();

        EditText input = findViewById(R.id.inputLetter);
        Button guess = findViewById(R.id.guessButton);

        guess.setOnClickListener(v -> {
            String t = input.getText().toString();

            if (t.length() != 1) {
                Toast.makeText(this, "Введите одну букву", Toast.LENGTH_SHORT).show();
                return;
            }

            char c = t.charAt(0);
            input.setText("");

            boolean ok = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == c) {
                    progress[i] = c;
                    ok = true;
                }
            }

            if (!ok) {
                lives--;

                if (wrongLetters.indexOf(String.valueOf(c)) == -1) {
                    wrongLetters.append(c).append(", ");
                }
            }

            updateUI();
        });
    }

    void updateUI() {
        ((TextView) findViewById(R.id.wordView)).setText(new String(progress));
        ((TextView) findViewById(R.id.livesView)).setText("Жизни: " + lives);

        ((TextView) findViewById(R.id.wrongLettersView))
                .setText("Неверные буквы: " + wrongLetters);

        // Виселица
        ImageView hang = findViewById(R.id.hangmanImage);
        int stage = 6 - lives;
        if (stage < 0) stage = 0;
        if (stage > 6) stage = 6;
        hang.setImageResource(hangmanStages[stage]);

        if (lives <= 0 || new String(progress).equals(word)) {
            ResultActivity.start(this, word, lives > 0);
            finish();
        }
    }
}
