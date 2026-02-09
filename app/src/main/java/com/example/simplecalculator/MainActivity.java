package com.example.simplecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
// Calculator UI + history toggle final version

    TextView tvDisplay, tvHistory;
    Button btnToggleMode;
    Calculator calculator;
    boolean justCalculated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        calculator = new Calculator();

        tvDisplay = findViewById(R.id.tvDisplay);
        tvHistory = findViewById(R.id.tvHistory);
        btnToggleMode = findViewById(R.id.btnToggleMode);

        setButton(R.id.btn0, "0");
        setButton(R.id.btn1, "1");
        setButton(R.id.btn2, "2");
        setButton(R.id.btn3, "3");
        setButton(R.id.btn4, "4");
        setButton(R.id.btn5, "5");
        setButton(R.id.btn6, "6");
        setButton(R.id.btn7, "7");
        setButton(R.id.btn8, "8");
        setButton(R.id.btn9, "9");

        setButton(R.id.btnPlus, "+");
        setButton(R.id.btnMinus, "-");
        setButton(R.id.btnMultiply, "*");
        setButton(R.id.btnDivide, "/");

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            calculator.clear();
            tvDisplay.setText("");
            justCalculated = false;
        });

        findViewById(R.id.btnEquals).setOnClickListener(v -> {
            int result = calculator.calculate();
            String line = calculator.getExpression() + "=" + result;
            tvDisplay.setText(line);

            calculator.addHistory(line);
            tvHistory.setText(calculator.getHistory());

            justCalculated = true;
        });

        btnToggleMode.setOnClickListener(v -> {
            calculator.toggleMode();

            if (calculator.isAdvancedMode()) {
                btnToggleMode.setText("HIDE HISTORY");
                tvHistory.setVisibility(View.VISIBLE);
                tvHistory.setText(calculator.getHistory());
            } else {
                btnToggleMode.setText("SHOW HISTORY");
                tvHistory.setVisibility(View.GONE);
            }
        });
        btnToggleMode.setText("SHOW HISTORY");
        tvHistory.setVisibility(View.GONE);


    }

    private void setButton(int id, String value) {
        findViewById(id).setOnClickListener(v -> {
            if (justCalculated) {
                calculator.clear();
                tvDisplay.setText("");
                justCalculated = false;
            }

            calculator.push(value);
            tvDisplay.setText(calculator.getExpression());
        });
    }
}
