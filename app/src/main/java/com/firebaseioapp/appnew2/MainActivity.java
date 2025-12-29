package com.firebaseioapp.appnew2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editVoltage, editResistance;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editVoltage = findViewById(R.id.editVoltage);
        editResistance = findViewById(R.id.editResistance);
        textResult = findViewById(R.id.textOhmResult);
        btnCopy = findViewById(R.id.btnCopyOhm);
        btnShare = findViewById(R.id.btnShareOhm);

        findViewById(R.id.btnCalculateOhm).setOnClickListener(v -> calculateOhm());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetOhm).setOnClickListener(v -> reset());
    }

    private void calculateOhm() {
        String vStr = editVoltage.getText().toString().trim();
        String rStr = editResistance.getText().toString().trim();

        if (vStr.isEmpty() || rStr.isEmpty()) {
            Toast.makeText(this, "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double voltage = Double.parseDouble(vStr);
        double resistance = Double.parseDouble(rStr);

        if (voltage <= 0 || resistance <= 0) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            return;
        }

        double current = voltage / resistance;
        double power = voltage * current;
        double energyPerHour = power; // Wh for 1 hour

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Current: " + df.format(current) + " A\n" +
                        "Power: " + df.format(power) + " W\n" +
                        "Energy per hour: " + df.format(energyPerHour) + " Wh";

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("OhmInsight", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editVoltage.setText("");
        editResistance.setText("");
        textResult.setText("Electrical results will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
