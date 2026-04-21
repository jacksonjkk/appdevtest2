package com.example.kengomaprimaryschool;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etAge, etClass, etContact;
    private Button btnSubmit;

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

        etName = findViewById(R.id.et_student_name);
        etAge = findViewById(R.id.et_student_age);
        etClass = findViewById(R.id.et_class_level);
        etContact = findViewById(R.id.et_parent_contact);
        btnSubmit = findViewById(R.id.btn_submit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                
                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, getString(R.string.error_empty_name), Toast.LENGTH_SHORT).show();
                } else {
                    String message = getString(R.string.registration_success, name);
                    Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
                    
                    clearFields();
                }
            }
        });
    }

    private void clearFields() {
        etName.setText("");
        etAge.setText("");
        etClass.setText("");
        etContact.setText("");
    }
}