package com.example.jnidemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // Déclaration des méthodes natives
    public native String helloFromJNI();
    public native int factorial(int n);
    public native String reverseString(String s);
    public native int sumArray(int[] values);

    static {
        System.loadLibrary("native-lib");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Récupération des TextView
        TextView tvHello = findViewById(R.id.tvHello);
        TextView tvFact = findViewById(R.id.tvFact);
        TextView tvReverse = findViewById(R.id.tvReverse);
        TextView tvArray = findViewById(R.id.tvArray);

        // Test de helloFromJNI
        tvHello.setText(helloFromJNI());

        // Test de factoriel
        int fact10 = factorial(10);
        if (fact10 >= 0) {
            tvFact.setText("Factoriel de 10 = " + fact10);
        } else {
            tvFact.setText("Erreur factoriel, code = " + fact10);
        }

        // Test d'inversion de chaîne
        String reversed = reverseString("JNI is powerful!");
        tvReverse.setText("Texte inverse : " + reversed);

        // Test de somme de tableau
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = sumArray(numbers);
        tvArray.setText("Somme du tableau = " + sum);
    }
}