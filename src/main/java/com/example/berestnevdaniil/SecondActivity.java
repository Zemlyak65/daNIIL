package com.example.berestnevdaniil;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private static final String TAG = "Logs";

    private static final String KEY_NAME = "key_name";
    private static final String KEY_GROUP = "key_group";
    private static final String KEY_AGE = "key_age";
    private static final String KEY_GRADE = "key_grade";

    private TextView tvResult;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Log.d(TAG, "SecondActivity: onCreate");

        tvResult = findViewById(R.id.tvResult);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();

        String name = intent.getStringExtra(KEY_NAME);
        String group = intent.getStringExtra(KEY_GROUP);
        String age = intent.getStringExtra(KEY_AGE);
        String grade = intent.getStringExtra(KEY_GRADE);

        String resultText = "ФИО: " + name + "\n" +
                "Группа: " + group + "\n" +
                "Возраст: " + age + "\n" +
                "Оценка: " + grade;

        tvResult.setText(resultText);

        btnBack.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "SecondActivity: onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "SecondActivity: onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "SecondActivity: onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "SecondActivity: onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "SecondActivity: onDestroy");
    }
}