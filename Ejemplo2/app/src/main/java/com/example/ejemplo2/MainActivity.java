package com.example.ejemplo;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText et1;
    private EditText et2;
    private TextView tv1;

    // Método que se ejecuta al iniciar la aplicación
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Permite utilizar toda la pantalla de la aplicación
        EdgeToEdge.enable(this);
        // Carga el diseño de la actividad
        setContentView(R.layout.activity_main);
        // Relaciona los componentes del XML con las variables Java
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv1 = findViewById(R.id.tv1);
    }
    // Método que se ejecutará cuando se presione el botón de sumar
    public void sumar(View view) {
        // Obtiene el valor ingresado en el primer campo
        String valor1 = et1.getText().toString();
        // Obtiene el valor ingresado en el segundo campo
        String valor2 = et2.getText().toString();
        // Convierte los valores de texto a números enteros
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);
        // Realiza la suma de los dos números
        int suma = nro1 + nro2;
        // Convierte el resultado de número a texto
        String resu = String.valueOf(suma);
        // Muestra el resultado en el TextView
        tv1.setText(resu);
    }
}