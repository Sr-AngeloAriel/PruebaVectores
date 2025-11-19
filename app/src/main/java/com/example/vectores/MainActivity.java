package com.example.vectores;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inicia directamente la primera actividad (equivalente a FirstPage en Flutter)
        Intent intent = new Intent(MainActivity.this, FirstActivity.class);
        startActivity(intent);
        finish(); // Cierra MainActivity para no volver atrás
    }
}
