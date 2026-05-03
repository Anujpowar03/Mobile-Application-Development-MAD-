package com.example.filehandling;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    Button b1, b2;
    TextView tv;
    EditText ed1;
    String data;
    private String file = "mydata.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.button);
        b2 = findViewById(R.id.button2);
        ed1 = findViewById(R.id.editText);
        tv = findViewById(R.id.textview2);

        // SAVE DATA
        b1.setOnClickListener(v -> {
            data = ed1.getText().toString();

            try {
                FileOutputStream fOut = openFileOutput(file, MODE_APPEND);
                fOut.write((data + "\n").getBytes()); // add newline
                fOut.close();

                Toast.makeText(getApplicationContext(), "File saved", Toast.LENGTH_SHORT).show();
                ed1.setText(""); // clear input

            } catch (Exception e) {
                Toast.makeText(getApplicationContext(), "Error saving file", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        });

        // READ DATA
        b2.setOnClickListener(v -> {
            try {
                FileInputStream fin = openFileInput(file);
                int c;
                StringBuilder temp = new StringBuilder(); // efficient

                while ((c = fin.read()) != -1) {
                    temp.append((char) c);
                }

                fin.close();
                tv.setText(temp.toString());

                Toast.makeText(getApplicationContext(), "File read", Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                Toast.makeText(getApplicationContext(), "Error reading file", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        });
    }
}