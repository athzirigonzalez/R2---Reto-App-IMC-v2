package com.tuusuario.appimcv2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView lblImcResultado, lblDescripcion;
    private ImageView imgEstado;
    private Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        lblImcResultado = findViewById(R.id.lblImcResultado);
        lblDescripcion = findViewById(R.id.lblDescripcion);
        imgEstado = findViewById(R.id.imgEstado);
        btnVolver = findViewById(R.id.btnVolver);

        // Recibir el dato enviado por la Activity anterior
        float imc = getIntent().getFloatExtra("VALOR_IMC", 0);

        // Mostrar el número con un decimal
        lblImcResultado.setText(String.format("%.1f", imc));

        // Evaluar rangos de IMC y cambiar presentación
        if (imc < 18.5) {
            lblDescripcion.setText("Bajo Peso");
            imgEstado.setImageResource(R.drawable.bajo_peso); // Asegúrate de tener esta imagen
        } else if (imc >= 18.5 && imc < 24.9) {
            lblDescripcion.setText("Peso Normal");
            imgEstado.setImageResource(R.drawable.normal);
        } else if (imc >= 25 && imc < 29.9) {
            lblDescripcion.setText("Sobrepeso");
            imgEstado.setImageResource(R.drawable.sobrepeso);
        } else {
            lblDescripcion.setText("Obesidad");
            imgEstado.setImageResource(R.drawable.obesidad);
        }

        // Botón para cerrar esta pantalla y regresar
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}