package com.example.vectores;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class ThirdActivity extends AppCompatActivity {

    private Button acceptButton;
    private LinearLayout resultContainer;
    private TextView titleText;
    private ArrayList<Integer> vector;
    private ArrayList<Integer> indices;
    private boolean accepted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        acceptButton = findViewById(R.id.accept_button);
        resultContainer = findViewById(R.id.result_container);
        titleText = findViewById(R.id.title_text);

        // Recuperar datos desde SecondActivity
        vector = getIntent().getIntegerArrayListExtra("vector");
        indices = getIntent().getIntegerArrayListExtra("indices");

        acceptButton.setOnClickListener(v -> accept());
    }

    private void accept() {
        accepted = true;
        showResult();
    }

    private void showResult() {
        resultContainer.removeAllViews();
        titleText.setText("Vector ordenado de mayor a menor:");
        titleText.setVisibility(View.VISIBLE);

        if (vector == null || indices == null) return;

        // Iniciar proceso recursivo
        showBoxesRecursively(0);
    }

    /** =========================================
     *     MOSTRAR LOS RESULTADOS RECURSIVAMENTE
     *  ========================================= */
    private void showBoxesRecursively(int index) {
        if (index >= indices.size()) return;

        int idx = indices.get(index);
        int value = vector.get(idx);

        TextView box = new TextView(this);
        box.setText(String.valueOf(value));
        box.setTextSize(22);
        box.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        box.setPadding(16, 16, 16, 16);
        box.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                150
        );
        params.setMargins(0, 10, 0, 10);

        resultContainer.addView(box, params);

        // llamada recursiva
        showBoxesRecursively(index + 1);
    }
}
