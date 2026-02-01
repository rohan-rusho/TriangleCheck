package com.app.testseries.govservices;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSideA, editTextSideB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTriangleCheckResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSideA = findViewById(R.id.editTextSideA);
        editTextSideB = findViewById(R.id.editTextSideB);
        btnCalculate = findViewById(R.id.btnCalculateTriangleCheck);
        btnCopy = findViewById(R.id.btnCopyTriangleCheck);
        btnShare = findViewById(R.id.btnShareTriangleCheck);
        btnReset = findViewById(R.id.btnResetTriangleCheck);
        resultCard = findViewById(R.id.resultCardTriangleCheck);
        textTriangleCheckResult = findViewById(R.id.textTriangleCheckResult);

        resultCard.setVisibility(View.VISIBLE);
        textTriangleCheckResult.setText("Possible triangle will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkTriangle();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void checkTriangle() {
        String aStr = editTextSideA.getText().toString().trim();
        String bStr = editTextSideB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both sides.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);

            // Triangle exists if both sides > 0 and sum > largest side
            if (a <= 0 || b <= 0) {
                resultText = "Both sides must be positive.";
            } else if (a + b > Math.max(a, b)) {
                // Any two positive lengths can form a triangle with the third side
                resultText = "Possible: YES\nSide A: " + a + ", Side B: " + b;
            } else {
                resultText = "Possible: NO\nSide A: " + a + ", Side B: " + b;
            }
            textTriangleCheckResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TriangleCheck Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSideA.setText("");
        editTextSideB.setText("");
        resultText = "";
        textTriangleCheckResult.setText("Possible triangle will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}