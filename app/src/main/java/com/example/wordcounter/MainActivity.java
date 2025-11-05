package com.example.wordcounter;

import com.example.wordcounter.core.WordsCounter;
import com.example.wordcounter.core.CharsCounter;
import com.example.wordcounter.core.SentenceCounter;
import com.example.wordcounter.core.NumberCounter;
import com.example.wordcounter.core.MetricCounter;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ArrayAdapter;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtInput;
    Spinner spMetric;
    Button btnCount;
    TextView lblResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtInput  = findViewById(R.id.txtInput);
        spMetric  = findViewById(R.id.spMetric);
        btnCount  = findViewById(R.id.btnCount);
        lblResult = findViewById(R.id.lblResult);

        // Spinner items from resources
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.metrics, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMetric.setAdapter(adapter);

        btnCount.setOnClickListener((View v) -> {
            String text = txtInput.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(MainActivity.this, getString(R.string.toast_empty_input), Toast.LENGTH_SHORT).show();

                return;
            }

            String metric = spMetric.getSelectedItem().toString();
            MetricCounter counter;

            if (metric.equals("Words"))       counter = new WordsCounter();
            else if (metric.equals("Chars"))  counter = new CharsCounter();
            else if (metric.equals("Sentences")) counter = new SentenceCounter();
            else if (metric.equals("Numbers"))   counter = new NumberCounter();
            else return;

            int result = counter.count(text);
            lblResult.setText(getString(R.string.result_format, metric, result));

        });

        // Edge-to-edge padding uses @+id/main from the layout root
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
