package com.example.berestnevdaniil;

import com.example.berestnevdaniil.R;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Logs";
    private static final String KEY_NAME = "key_name";
    private static final String KEY_GROUP = "key_group";
    private static final String KEY_AGE = "key_age";
    private static final String KEY_GRADE = "key_grade";

    private EditText etFullName, etGroup, etAge, etGrade;
    private Button btnProgrammatic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "MainActivity: onCreate");

        etFullName = findViewById(R.id.etFullName);
        etGroup = findViewById(R.id.etGroup);
        etAge = findViewById(R.id.etAge);
        etGrade = findViewById(R.id.etGrade);
        btnProgrammatic = findViewById(R.id.btnProgrammatic);

        btnProgrammatic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSecondActivity();
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "MainActivity: onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "MainActivity: onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "MainActivity: onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "MainActivity: onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "MainActivity: onDestroy");
    }

    public void onStartSecondDeclarative(View view) {
        openSecondActivity();
    }
    private void openSecondActivity() {
        String name = etFullName.getText().toString();
        String group = etGroup.getText().toString();
        String age = etAge.getText().toString();
        String grade = etGrade.getText().toString();

        if (name.isEmpty()) {
            Toast.makeText(this, "Введите ФИО", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(MainActivity.this, SecondActivity.class);

        intent.putExtra(KEY_NAME, name);
        intent.putExtra(KEY_GROUP, group);
        intent.putExtra(KEY_AGE, age);
        intent.putExtra(KEY_GRADE, grade);

        startActivity(intent);
    }
}