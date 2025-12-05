package com.examples.backpercent;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFinalValue, editTextPercent;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textBackPercentResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFinalValue = findViewById(R.id.editTextFinalValue);
        editTextPercent = findViewById(R.id.editTextPercent);
        btnCalc = findViewById(R.id.btnCalculateBackPercent);
        btnCopy = findViewById(R.id.btnCopyBackPercent);
        btnShare = findViewById(R.id.btnShareBackPercent);
        btnReset = findViewById(R.id.btnResetBackPercent);
        resultCard = findViewById(R.id.resultCardBackPercent);
        textBackPercentResult = findViewById(R.id.textBackPercentResult);

        resultCard.setVisibility(View.VISIBLE);
        textBackPercentResult.setText("Original value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateOriginalValue();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateOriginalValue() {
        String finalStr = editTextFinalValue.getText().toString().trim();
        String percentStr = editTextPercent.getText().toString().trim();

        if (finalStr.isEmpty() || percentStr.isEmpty()) {
            Toast.makeText(this, "Enter both value and percent.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double finalVal = Double.parseDouble(finalStr);
            double percent = Double.parseDouble(percentStr);

            if (finalVal <= 0 || percent < 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Original = Final / (1 + percent/100)
            double original = finalVal / (1 + percent / 100.0);

            resultText = "Original value: " + format.format(original);
            textBackPercentResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("BackPercent Result", resultText);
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
        editTextFinalValue.setText("");
        editTextPercent.setText("");
        resultText = "";
        textBackPercentResult.setText("Original value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}