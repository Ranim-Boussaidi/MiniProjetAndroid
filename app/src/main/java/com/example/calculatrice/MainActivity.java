package com.example.calculatrice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText c1, c2;
    private Button bplus, bmoins, bmult, bdiv;
    private TextView resultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        c1 = findViewById(R.id.c1);
        c2 = findViewById(R.id.c2);
        bplus = findViewById(R.id.bplus);
        bmoins = findViewById(R.id.bmoins);
        bmult = findViewById(R.id.bmult);
        bdiv = findViewById(R.id.bdiv);
        resultat = findViewById(R.id.resultat);


        bplus.setOnClickListener(v -> calcul('+'));
        bmoins.setOnClickListener(v -> calcul('-'));
        bmult.setOnClickListener(v -> calcul('*'));
        bdiv.setOnClickListener(v -> calcul('/'));
    }

    private void calcul(char op) {
        String n1 = c1.getText().toString();
        String n2 = c2.getText().toString();

        if (!n1.isEmpty() && !n2.isEmpty()) {
            double a = Double.parseDouble(n1);
            double b = Double.parseDouble(n2);
            double res = 0;

            switch (op) {
                case '+':
                    res = a + b;
                    break;
                case '-':
                    res = a - b;
                    break;
                case '*':
                    res = a * b;
                    break;
                case '/':
                    if (b != 0) {
                        res = a / b;
                    } else {
                        resultat.setText("Erreur: division par zéro");
                        return; 
                    }
                    break;
            }
            resultat.setText("Résultat : " + res);
        } else {
            resultat.setText("Veuillez entrer 2 nombres");
        }
    }

}
