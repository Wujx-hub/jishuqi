package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSun = findViewById(R.id.btnSun);
        TextView tvSun = findViewById(R.id.tvSun);

        btnSun.setOnClickListener(v -> {
            count++;
            tvSun.setText(String.valueOf(count));
        });
    }
}
