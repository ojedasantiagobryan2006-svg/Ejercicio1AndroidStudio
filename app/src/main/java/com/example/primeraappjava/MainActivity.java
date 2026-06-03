package com.example.primeraappjava;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private EditText nameInput;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        resultText = findViewById(R.id.resultText);
        Button greetingButton = findViewById(R.id.greetingButton);
        Button clearButton = findViewById(R.id.clearButton);

        greetingButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showGreeting();
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clearScreen();
            }
        });
    }

    private void showGreeting() {
        String name = nameInput.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Escribe tu nombre primero", Toast.LENGTH_SHORT).show();
            resultText.setText("Hola, estudiante Android");
            return;
        }

        resultText.setText("Hola, " + name + ". Tu primera app funciona.");
        Toast.makeText(this, "Boton presionado", Toast.LENGTH_SHORT).show();
    }

    private void clearScreen() {
        nameInput.setText("");
        resultText.setText("Tu mensaje aparecera aqui");
        nameInput.requestFocus();
    }
}
