package com.example.jnidemo;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;

public class MainActivity extends AppCompatActivity {

    // Déclaration des methodes natives
    public native boolean isDebugDetected();
    public native String helloFromJNI();
    public native int factorial(int n);

    static {
        System.loadLibrary("native-lib");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvStatus = findViewById(R.id.tvStatus);
        TextView tvHello = findViewById(R.id.tvHello);
        TextView tvFact = findViewById(R.id.tvFact);

        // Verification de l'environnement
        boolean suspicious = isDebugDetected();

        if (suspicious) {
            tvStatus.setText(getString(R.string.status_suspect));
            tvStatus.setTextColor(Color.RED);
            tvHello.setText(getString(R.string.native_disabled));
            tvFact.setText(getString(R.string.calc_blocked));
        } else {
            tvStatus.setText(getString(R.string.status_ok));
            tvStatus.setTextColor(Color.parseColor("#2E7D32"));
            tvHello.setText(helloFromJNI());

            // Calcul factoriel uniquement si environnement sur
            int result = factorial(10);
            if (result >= 0) {
                tvFact.setText(getString(R.string.factorial_result, result));
            } else {
                tvFact.setText(getString(R.string.factorial_error));
            }
        }
    }
}