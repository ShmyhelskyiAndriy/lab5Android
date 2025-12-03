package com.ldubgd.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button one;
    Button two;
    Button three;
    Button four;
    Button five;
    Button six;
    Button seven;
    Button eight;
    Button nine;
    Button zero;
    Button clear;
    Button add;
    Button minus;
    Button multiply;
    Button divide;
    Button equal;
    TextView result;

    double a = 0;
    double b = 0;
    String operation = "";
    boolean isNew = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        one = findViewById(R.id.one);
        two = findViewById(R.id.two);
        three = findViewById(R.id.three);
        four = findViewById(R.id.four);
        five = findViewById(R.id.five);
        six = findViewById(R.id.six);
        seven = findViewById(R.id.seven);
        eight = findViewById(R.id.eight);
        nine = findViewById(R.id.nine);
        zero = findViewById(R.id.zero);

        clear = findViewById(R.id.clear);
        add = findViewById(R.id.add);
        minus = findViewById(R.id.minus);
        multiply = findViewById(R.id.multiply);
        divide = findViewById(R.id.divide);
        equal = findViewById(R.id.equal);
        result = findViewById(R.id.result);


        one.setOnClickListener(v -> appendNumber("1"));
        two.setOnClickListener(v -> appendNumber("2"));
        three.setOnClickListener(v -> appendNumber("3"));
        four.setOnClickListener(v -> appendNumber("4"));
        five.setOnClickListener(v -> appendNumber("5"));
        six.setOnClickListener(v -> appendNumber("6"));
        seven.setOnClickListener(v -> appendNumber("7"));
        eight.setOnClickListener(v -> appendNumber("8"));
        nine.setOnClickListener(v -> appendNumber("9"));
        zero.setOnClickListener(v -> appendNumber("0"));


        clear.setOnClickListener(v -> {
            result.setText("0");
            a = 0;
            b = 0;
            operation = "";
            isNew = true;
        });


        add.setOnClickListener(v -> setOperation("+"));
        minus.setOnClickListener(v -> setOperation("-"));
        multiply.setOnClickListener(v -> setOperation("*"));
        divide.setOnClickListener(v -> setOperation("/"));


        equal.setOnClickListener(v -> calculate());
    }


    private void appendNumber(String num) {
        if (isNew || result.getText().toString().equals("0")) {
            result.setText(num);
            isNew = false;
        } else {
            result.setText(result.getText().toString() + num);
        }
    }


    private void setOperation(String op) {
        a = Double.parseDouble(result.getText().toString());
        operation = op;
        isNew = true;
    }


    private void calculate() {
        b = Double.parseDouble(result.getText().toString());
        double r = 0;

        switch (operation) {
            case "+":
                r = a + b;
                break;
            case "-":
                r = a - b;
                break;
            case "*":
                r = a * b;
                break;
            case "/":
                if (b != 0) r = a / b;
                else {
                    result.setText("Error");
                    return;
                }
                break;
        }

        result.setText(removeZero(r));
        isNew = true;
    }

    private String removeZero(double x) {
        if (x == (int) x) return String.valueOf((int) x);
        return String.valueOf(x);
    }
}
