package com.example.hamburgueriay;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {



    int quantidade = 0;
    EditText editNome;
    Button btnEnviarPedido;

    public MainActivity() {


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView textQuantidade = findViewById(R.id.textQuantidade);
        TextView textPreco = findViewById(R.id.textPreco);

        Button btnMais = findViewById(R.id.btnMais);
        Button btnMenos = findViewById(R.id.btnMenos);

        CheckBox checkQueijo = findViewById(R.id.checkQueijo);
        CheckBox checkBacon = findViewById(R.id.checkBacon);
        CheckBox checkOvo = findViewById(R.id.checkOvo);
        CheckBox checkBatata = findViewById(R.id.checkBatata);

        btnMais.setOnClickListener(v -> {
            quantidade++;
            textQuantidade.setText(String.valueOf(quantidade));
            calcularPreco(textPreco, checkQueijo, checkBacon, checkOvo, checkBatata);
        });

        btnMenos.setOnClickListener(v -> {
            if (quantidade > 0) {
                quantidade--;
                textQuantidade.setText(String.valueOf(quantidade));
                calcularPreco(textPreco, checkQueijo, checkBacon, checkOvo, checkBatata);



            }
        });

        checkQueijo.setOnCheckedChangeListener((buttonView, isChecked) -> calcularPreco(textPreco, checkQueijo, checkBacon, checkOvo, checkBatata));
        checkBacon.setOnCheckedChangeListener((buttonView, isChecked) -> calcularPreco(textPreco, checkQueijo, checkBacon, checkOvo, checkBatata));
        checkOvo.setOnCheckedChangeListener((buttonView, isChecked) -> calcularPreco(textPreco, checkQueijo, checkBacon, checkOvo, checkBatata));
        checkBatata.setOnCheckedChangeListener((buttonView, isChecked) -> calcularPreco(textPreco, checkQueijo, checkBacon, checkOvo, checkBatata));

        // Initial price calculation
        calcularPreco(textPreco, checkQueijo, checkBacon, checkOvo, checkBatata);
    }

    @SuppressLint("DefaultLocale")
    private void calcularPreco(TextView textPreco, CheckBox queijo, CheckBox bacon, CheckBox ovo, CheckBox batata) {
        double precoBase = 15.0;
        if (queijo.isChecked()) {
            precoBase += 2.0; // Queijo extra
        }
        if (bacon.isChecked()) {
            precoBase += 3.0; // Bacon
        }
        if (ovo.isChecked()) {
            precoBase += 1.5; // Ovo
        }
        if (batata.isChecked()) {
            precoBase += 1.0; // Batata palha
        }

        double precoFinal = precoBase * quantidade;
        // Format to 2 decimal places
        textPreco.setText(String.format("R$ %.2f", precoFinal));

    }
}
