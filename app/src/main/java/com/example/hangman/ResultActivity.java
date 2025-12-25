package com.example.hangman;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;

public class ResultActivity extends Activity {

    public static void start(Activity a, String word, boolean win) {
        Intent i = new Intent(a, ResultActivity.class);
        i.putExtra("word", word);
        i.putExtra("win", win);
        a.startActivity(i);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_result);

        String w = getIntent().getStringExtra("word");
        boolean win = getIntent().getBooleanExtra("win", false);

        ((TextView) findViewById(R.id.resultText)).setText(win ? "Вы выиграли!" : "Вы проиграли!");
        ((TextView) findViewById(R.id.answerText)).setText("Слово: " + w);

        findViewById(R.id.newGameBtn).setOnClickListener(v -> {
            startActivity(new Intent(this, GameActivity.class));
        });

        findViewById(R.id.shareBtn).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT, "Мой результат: " + (win ? "победа" : "поражение") + ". Слово: " + w);
            startActivity(Intent.createChooser(i, "Поделиться"));
        });

        findViewById(R.id.settingsBtn2).setOnClickListener(v -> {
            startActivity(new Intent(this, SettingsActivity.class));
        });
    }
}
