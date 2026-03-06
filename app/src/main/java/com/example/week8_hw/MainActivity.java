package com.example.week8_hw;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView textResult;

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
        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);
    }
    public void add(View view){
        //how I learned to convert EditText to integer:
        //https://stackoverflow.com/questions/15037465/converting-edittext-to-int-android
        int x = Integer.parseInt(inputFirstNumber.getText().toString());
        int y = Integer.parseInt(inputSecondNumber.getText().toString());

        int result = x + y;
        //I used this to understand how to convert integer result to string
        //https://docs.oracle.com/javase/8/docs/api/java/lang/String.html#valueOf-int-

        textResult.setText(String.valueOf(result));
    }
    public void substract(View view){
        int x = Integer.parseInt(inputFirstNumber.getText().toString());
        int y = Integer.parseInt(inputSecondNumber.getText().toString());

        int result = x - y;

        textResult.setText(String.valueOf(result));
    }
    public void multiply(View view){
        int x = Integer.parseInt(inputFirstNumber.getText().toString());
        int y = Integer.parseInt(inputSecondNumber.getText().toString());

        int result = x * y;

        textResult.setText(String.valueOf(result));
    }
    public void divide(View view){
        int x = Integer.parseInt(inputFirstNumber.getText().toString());
        int y = Integer.parseInt(inputSecondNumber.getText().toString());

        int result = x / y;

        textResult.setText(String.valueOf(result));
    }
}