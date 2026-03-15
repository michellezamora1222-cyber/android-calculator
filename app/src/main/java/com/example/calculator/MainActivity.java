package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) { // FUNCION O EVENTO QUE SE EJECUTA CUANDO SE CARGA O SE MUESTRA LA ACTIVIDAD
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //SELECCIONAMOS EL BOTON
        Button buttonStartCalculator = findViewById(R.id.button_start_calculator);

        // REGISTRAMOS EL LISTENER PARA EL BOTON QUE CAMBIARA DE ACTIVITY
        buttonStartCalculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { // EN ESTE EVENTO CLICK INICIALIZAMOS EL SIGUIENTE ACTIVITY
                Intent intent = new Intent(MainActivity.this, CalculatorActivity.class); // EN ESTA LINEA INDICAMOS A QUE ACTIVITY SE VA A DIRIGIR EL USUARIO
                startActivity(intent); // INICIALIZAMOS EL SIGUIENTE ACTIVITY
            }
        });
    }
}