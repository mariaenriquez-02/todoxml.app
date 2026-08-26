package com.example.ejemplo1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText et1;
    private EditText et2;
    private TextView tv1;

    // Guarda cuál operación se eligió: "suma", "resta", "multiplicacion" o "division"
    private String operacionElegida = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv1 = findViewById(R.id.tv1);
    }

    // Los 4 botones de operación solo guardan cuál se eligió
    public void elegirSumar(View view) {
        operacionElegida = "suma";
        Toast.makeText(this, "Operación elegida: Suma", Toast.LENGTH_SHORT).show();
    }

    public void elegirRestar(View view) {
        operacionElegida = "resta";
        Toast.makeText(this, "Operación elegida: Resta", Toast.LENGTH_SHORT).show();
    }

    public void elegirMultiplicar(View view) {
        operacionElegida = "multiplicacion";
        Toast.makeText(this, "Operación elegida: Multiplicación", Toast.LENGTH_SHORT).show();
    }

    public void elegirDividir(View view) {
        operacionElegida = "division";
        Toast.makeText(this, "Operación elegida: División", Toast.LENGTH_SHORT).show();
    }

    // Este botón calcula y muestra el resultado según la operación elegida
    public void mostrarResultado(View view) {
        int nro1 = Integer.parseInt(et1.getText().toString());
        int nro2 = Integer.parseInt(et2.getText().toString());
        double resultado;

        switch (operacionElegida) {
            case "suma":
                resultado = nro1 + nro2;
                tv1.setText(String.valueOf(resultado));
                break;
            case "resta":
                resultado = nro1 - nro2;
                tv1.setText(String.valueOf(resultado));
                break;
            case "multiplicacion":
                resultado = nro1 * nro2;
                tv1.setText(String.valueOf(resultado));
                break;
            case "division":
                if (nro2 == 0) {
                    tv1.setText("Error: no se puede dividir entre 0");
                } else {
                    resultado = (double) nro1 / nro2;
                    tv1.setText(String.valueOf(resultado));
                }
                break;
            default:
                tv1.setText("Selecciona una operación primero");
        }
    }

    public void limpiar(View view) {
        et1.setText("");
        et2.setText("");
        tv1.setText("");
        operacionElegida = "";
    }

    public void salir(View view) {
        finish();
    }
}