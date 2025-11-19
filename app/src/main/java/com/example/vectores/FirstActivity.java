package com.example.vectores;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputType;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class FirstActivity extends AppCompatActivity {

    private EditText nInput;
    private LinearLayout fieldsContainer;
    private TextView errorText;
    private ArrayList<EditText> valueInputs = new ArrayList<>();
    private Button generateButton, continueButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        nInput = findViewById(R.id.n_input);
        fieldsContainer = findViewById(R.id.fields_container);
        errorText = findViewById(R.id.error_text);
        generateButton = findViewById(R.id.generate_button);
        continueButton = findViewById(R.id.continue_button);

        continueButton.setVisibility(View.GONE);

        generateButton.setOnClickListener(v -> generateFields());
        continueButton.setOnClickListener(v -> goToSecondPage());
    }

    private void generateFields() {
        fieldsContainer.removeAllViews();
        valueInputs.clear();
        errorText.setText("");

        String nText = nInput.getText().toString().trim();
        if (nText.isEmpty()) {
            errorText.setText("Ingrese un número entero mayor que 0");
            return;
        }

        int n;
        try {
            n = Integer.parseInt(nText);
            if (n <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            errorText.setText("Ingrese un número entero mayor que 0");
            return;
        }

        createFieldsRecursively(n, 0);

        continueButton.setVisibility(View.VISIBLE);
    }

    /** ===============================
     *   CREAR CAMPOS DE TEXTO RECURSIVAMENTE
     *  =============================== */
    private void createFieldsRecursively(int total, int index) {
        if (index >= total) return;

        EditText input = new EditText(this);
        input.setHint("Elemento [" + index + "]");
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_SIGNED);
        input.setKeyListener(DigitsKeyListener.getInstance("0123456789-"));
        input.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(10) });

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 10, 0, 10);

        fieldsContainer.addView(input, params);
        valueInputs.add(input);

        // LLAMADA RECURSIVA
        createFieldsRecursively(total, index + 1);
    }

    private void goToSecondPage() {
        ArrayList<Integer> vector = new ArrayList<>();
        errorText.setText("");

        readValuesRecursively(vector, 0);
    }

    /** ===============================
     *     LEER LOS VALORES RECURSIVAMENTE
     *  =============================== */
    private void readValuesRecursively(ArrayList<Integer> vector, int index) {
        if (index >= valueInputs.size()) {
            // cuando termina, enviamos a la siguiente Activity
            Intent intent = new Intent(FirstActivity.this, SecondActivity.class);
            intent.putIntegerArrayListExtra("vector", vector);
            startActivity(intent);
            return;
        }

        String text = valueInputs.get(index).getText().toString().trim();

        try {
            vector.add(Integer.parseInt(text));
        } catch (NumberFormatException e) {
            errorText.setText("Todos los valores deben ser enteros.");
            return;
        }

        // Llamada recursiva
        readValuesRecursively(vector, index + 1);
    }
}
