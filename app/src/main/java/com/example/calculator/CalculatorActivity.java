package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.renderscript.ScriptGroup;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class CalculatorActivity extends AppCompatActivity {

    private enum Operation {
        ADDITION,
        SUBSTRACTION,
        MULTIPLICATION,
        DIVISION
    }
    private double result;
    private Operation currentOperation;
    private TextInputEditText calculatorInput;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator);

        //INICIALIZAMOS LOS ATRIBUTOS
        this.calculatorInput = findViewById(R.id.calculatorInput);
        this.textResult = findViewById(R.id.text_result);
        this.currentOperation = null;
        this.result = 0;

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button buttonAddition = findViewById(R.id.button_addition);
        buttonAddition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCurrentResult();
                currentOperation = Operation.ADDITION;
            }
        });

        Button buttonSubstraction = findViewById(R.id.button_substraction);
        buttonSubstraction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCurrentResult();
                currentOperation = Operation.SUBSTRACTION;
            }
        });

        Button buttonMultiplication = findViewById(R.id.button_multiplication);
        buttonMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCurrentResult();
                currentOperation = Operation.MULTIPLICATION;
            }
        });

        Button buttonDivision = findViewById(R.id.button_division);
        buttonDivision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCurrentResult();
                currentOperation = Operation.DIVISION;
            }
        });

        Button buttonResult = findViewById(R.id.button_result);
        buttonResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCurrentResult();
                currentOperation = null;
                textResult.setText(String.format("Resultado: %.2f", result));
            }
        });

        Button buttonClear = findViewById(R.id.button_clear);
        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = null;
                result = 0;
                textResult.setText("");
                calculatorInput.setText("");
            }
        });
    }

    private double getInputValue() {
        String value = this.calculatorInput.getText().toString();
        if (value.trim().isEmpty()) {
            return 0;
        }
        this.calculatorInput.setText("");
        return Double.parseDouble(value);
    }

    private void calculateCurrentResult() {
        if (this.currentOperation == null) {
            this.result = this.getInputValue();
            this.textResult.setText(String.format("Calculado: %.2f",  this.result));
            return;
        }

        switch (this.currentOperation) {
            case ADDITION:
                this.result += this.getInputValue();
                break;
            case SUBSTRACTION:
                this.result -= this.getInputValue();
                break;
            case MULTIPLICATION:
                this.result = this.result * this.getInputValue();
                break;
            case DIVISION:
                this.result = this.result / this.getInputValue();
                break;
        }
        this.textResult.setText(String.format("Calculado: %.2f",  this.result));
    }

}