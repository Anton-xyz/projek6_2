package com.example.projek6;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText edtNumber;
    Spinner spinnerType;
    Button btnAlert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNumber = findViewById(R.id.edtNumber);
        spinnerType = findViewById(R.id.spinnerType);
        btnAlert = findViewById(R.id.btnAlert);

        String[] types = {"School", "Office", "Home", "Police"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);

        btnAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String number = edtNumber.getText().toString();
                String type = spinnerType.getSelectedItem().toString();

                if (number.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Nomor belum diisi!", Toast.LENGTH_SHORT).show();
                    return;
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Alert");
                builder.setMessage("No Telp " + type + " anda " + number +
                        ". Klik OK jika sudah benar, atau Cancel jika salah.");

                builder.setPositiveButton("OK", null);
                builder.setNegativeButton("Cancel", null);

                builder.show();
            }
        });
    }
}
