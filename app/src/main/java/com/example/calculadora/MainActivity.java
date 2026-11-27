package com.example.calculadora;

import android.os.Bundle;
import android.view.View; // IMPORT AGREGADO
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView; // IMPORT AGREGADO

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    private EditText entradaEditText;
    private TextView resultadoTextView;
    private Button calculadoraButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        entradaEditText = findViewById(R.id.editTextNumberDecimal);
        resultadoTextView = findViewById(R.id.textView2);
        calculadoraButton = findViewById(R.id.button16);

        // Listener corregido
        calculadoraButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { // 'onClick' en minúscula y espacio en 'View v'
                calcularResultado(); // Agregado el punto y coma ';'
            }
        });
    }

    // Método para calcular el resultado
    private void calcularResultado() {
        String expresion = entradaEditText.getText().toString(); // Se removió el acento 'ó'

        try {
            // Evaluar la expresión matemática
            double resultado = evaluarExpresion(expresion);
            resultadoTextView.setText("Resultado: " + resultado);
        } catch (Exception e) { // Cambiado 'Excepcion' por 'Exception'
            resultadoTextView.setText("Error: Expresión inválida");
        }
    }

    // Método para evaluar la expresión matemática usando exp4j
    private double evaluarExpresion(String expresion) {
        Expression expression = new ExpressionBuilder(expresion).build();
        return expression.evaluate(); // Cambiado 'espression' por 'expression'
    }
}