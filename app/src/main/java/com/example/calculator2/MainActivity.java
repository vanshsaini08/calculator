package com.example.calculator2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity {

    TextView input, output;

    Button clear, all_clear, equal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });


        input = findViewById(R.id.input);
        output = findViewById(R.id.output);


        clear = findViewById(R.id.btnA);
        all_clear = findViewById(R.id.btnB);
        equal = findViewById(R.id.btnI);


        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {

                    String expression =
                            input.getText().toString();


                    expression = expression.replace("×", "*");

                    Context context = Context.enter();

                    context.setOptimizationLevel(-1);

                    Scriptable scriptable =
                            context.initSafeStandardObjects();

                    String result =
                            context.evaluateString(
                                    scriptable,
                                    expression,
                                    "JavaScript",
                                    1,
                                    null
                            ).toString();

                    output.setText(result);

                } catch (Exception e) {

                    output.setText("Error");
                }
            }
        });


        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String text =
                        input.getText().toString();

                if (text.length() > 0) {

                    input.setText(
                            text.substring(0,
                                    text.length() - 1)
                    );
                }
            }
        });


        all_clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                input.setText("");

                output.setText("0");
            }
        });
    }


    public void getvalue(View view) {

        Button button = (Button) view;

        String buttonText =
                button.getText().toString();

        input.setText(
                input.getText().toString() + buttonText
        );
    }
}