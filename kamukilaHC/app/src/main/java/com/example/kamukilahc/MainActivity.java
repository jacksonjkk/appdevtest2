package com.example.kamukilahc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPatientName, etPatientAge;
    private CheckBox cbFever, cbCough, cbHeadache, cbStomachPain;
    private RadioGroup rgSeverity;
    private TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize viewsemove the trailing comma and space
        etPatientName = findViewById(R.id.etPatientName);
        etPatientAge = findViewById(R.id.etPatientAge);
        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbStomachPain = findViewById(R.id.cbStomachPain);
        rgSeverity = findViewById(R.id.rgSeverity);
        tvSummary = findViewById(R.id.tvSummary);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> displaySummary());
    }

    private void displaySummary() {
        String name = etPatientName.getText().toString().trim();
        String age = etPatientAge.getText().toString().trim();

        if (name.isEmpty() || age.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_fill_fields), Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder symptoms = new StringBuilder();
        if (cbFever.isChecked()) symptoms.append(getString(R.string.symptom_fever)).append(", ");
        if (cbCough.isChecked()) symptoms.append(getString(R.string.symptom_cough)).append(", ");
        if (cbHeadache.isChecked()) symptoms.append(getString(R.string.symptom_headache)).append(", ");
        if (cbStomachPain.isChecked()) symptoms.append(getString(R.string.symptom_stomach_pain)).append(", ");

        String symptomsList = symptoms.toString();
        if (symptomsList.isEmpty()) {
            symptomsList = "None";
        } else {
            // this removes the comma and space
            symptomsList = symptomsList.substring(0, symptomsList.length() - 2);
        }

        int selectedId = rgSeverity.getCheckedRadioButtonId();
        String severity;
        if (selectedId != -1) {
            RadioButton rbSelected = findViewById(selectedId);
            severity = rbSelected.getText().toString();
        } else {
            Toast.makeText(this, getString(R.string.error_select_severity), Toast.LENGTH_SHORT).show();
            return;
        }

        String summary = getString(R.string.summary_header) + "\n" +
                String.format(getString(R.string.summary_name), name) + "\n" +
                String.format(getString(R.string.summary_age), age) + "\n" +
                String.format(getString(R.string.summary_symptoms), symptomsList) + "\n" +
                String.format(getString(R.string.summary_severity), severity);

        tvSummary.setText(summary);
    }
}