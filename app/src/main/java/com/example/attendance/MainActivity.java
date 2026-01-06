package com.example.attendance;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText etName, etId;
    Button btnSave;
    TextView tvResult, tvDate;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etId = findViewById(R.id.etId);
        btnSave = findViewById(R.id.btnSave);
        tvResult = findViewById(R.id.tvResult);
        tvDate = findViewById(R.id.tvDate);

        db = new DatabaseHelper(this);

        String today = new SimpleDateFormat(
                "dd MMM yyyy",
                Locale.getDefault()
        ).format(new Date());

        tvDate.setText("Date: " + today);

        btnSave.setOnClickListener(v -> {
            db.insertData(
                    etName.getText().toString(),
                    etId.getText().toString()
            );

            Cursor c = db.getData();
            StringBuilder sb = new StringBuilder();

            while (c.moveToNext()) {
                sb.append(c.getString(1))
                        .append(" - ")
                        .append(c.getString(2))
                        .append("\n");
            }

            tvResult.setText(sb.toString());
        });
    }
}
