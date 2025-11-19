package com.example.vectores;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;
import android.view.View;

public class SecondActivity extends AppCompatActivity {

    private Button acceptButton, nextButton;
    private LinearLayout indicesContainer;
    private TextView titleText;
    private ArrayList<Integer> vector;   // Vector original
    private ArrayList<Integer> indices;  // Vector de índices ordenado
    private boolean accepted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Referencias a los elementos del layout
        acceptButton = findViewById(R.id.accept_button);
        nextButton = findViewById(R.id.next_button);
        indicesContainer = findViewById(R.id.indices_container);
        titleText = findViewById(R.id.title_text);

        // Ocultar botón para continuar hasta terminar el ordenamiento
        nextButton.setVisibility(View.GONE);

        // Recibir el vector original enviado desde FirstActivity
        vector = getIntent().getIntegerArrayListExtra("vector");
        if (vector == null) vector = new ArrayList<>();

        // Evento del botón "Aceptar"
        acceptButton.setOnClickListener(v -> accept());

        // Evento para ir a la siguiente pantalla
        nextButton.setOnClickListener(v -> goToThirdPage());
    }

    private void accept() {

        // Crear lista de índices: [0, 1, 2, ...]
        indices = new ArrayList<>();
        int n = vector.size();

        int i = 0;
        while (i < n) {
            indices.add(i);
            i++;
        }

        // ---------------------------------------------------------
        // ORDENAMIENTO MANUAL DEL VECTOR DE ÍNDICES (de mayor a menor)
        // ---------------------------------------------------------


        i = 0;
        while (i < indices.size() - 1) {

            int j = i + 1;

            while (j < indices.size()) {

                // Obtener las posiciones reales
                int idxI = indices.get(i);
                int idxJ = indices.get(j);

                // Obtener mayor y menor
                int mayor = Math.max(vector.get(idxI), vector.get(idxJ));
                int menor = Math.min(vector.get(idxI), vector.get(idxJ));

                // Si el segundo valor es el mayor, intercambiamos índices
                if (mayor == vector.get(idxJ)) {
                    int temp = indices.get(i);
                    indices.set(i, indices.get(j));
                    indices.set(j, temp);
                }

                j++;
            }

            i++;
        }

        accepted = true;
        showIndices();
    }

    private void showIndices() {

        // Mostrar el vector de índices ordenados
        indicesContainer.removeAllViews();
        titleText.setText("Vector de índices (ordenado de mayor a menor):");

        int i = 0;
        while (i < indices.size()) {

            // Cada índice se muestra en una cajita
            TextView box = new TextView(this);
            box.setText(String.valueOf(indices.get(i)));
            box.setTextSize(22);
            box.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);
            box.setPadding(16, 16, 16, 16);
            box.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 10, 0, 10);

            indicesContainer.addView(box, params);

            i++;
        }

        // Ahora sí se muestra el botón para continuar
        nextButton.setVisibility(View.VISIBLE);
    }

    private void goToThirdPage() {

        // Enviar el vector original y los índices ordenados a ThirdActivity
        if (!accepted || indices == null) return;

        Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
        intent.putIntegerArrayListExtra("vector", vector);
        intent.putIntegerArrayListExtra("indices", indices);
        startActivity(intent);
    }
}
