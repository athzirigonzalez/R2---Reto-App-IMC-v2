package com.tuusuario.appimcv2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtPeso, txtEstatura;
    private Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtPeso = findViewById(R.id.txtPeso);
        txtEstatura = findViewById(R.id.txtEstatura);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String pesoStr = txtPeso.getText().toString();
                String estaturaStr = txtEstatura.getText().toString();

                if (!pesoStr.isEmpty() && !estaturaStr.isEmpty()) {
                    float peso = Float.parseFloat(pesoStr);
                    float estatura = Float.parseFloat(estaturaStr);

                    // Operación matemática del IMC
                    float imc = peso / (estatura * estatura);

                    // Crear Intent para abrir la segunda Activity
                    Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                    intent.putExtra("VALOR_IMC", imc);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Por favor, llena ambos campos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}