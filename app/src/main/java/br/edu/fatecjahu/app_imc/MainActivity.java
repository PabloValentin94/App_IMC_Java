package br.edu.fatecjahu.app_imc;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView lbl_titulo_main, lbl_medida_peso, lbl_medida_altura;

    EditText txt_medida_peso, txt_medida_altura;

    Button btn_enviar_dados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        this.setupElementsReferences();

        btn_enviar_dados.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent navigation = new Intent(getCurrentContext(), ResultActivity.class);

                Bundle navigationParams = new Bundle();

                navigationParams.putDouble("PESO", Double.parseDouble(txt_medida_peso.getText().toString()));
                navigationParams.putDouble("ALTURA", Double.parseDouble(txt_medida_altura.getText().toString()));

                navigation.putExtras(navigationParams);

                startActivity(navigation);
            }
        });
    }

    private void setupElementsReferences() {
        lbl_titulo_main = findViewById(R.id.lbl_titulo_main);
        lbl_medida_peso = findViewById(R.id.lbl_medida_peso);
        lbl_medida_altura = findViewById(R.id.lbl_medida_altura);

        txt_medida_peso = findViewById(R.id.txt_medida_peso);
        txt_medida_altura = findViewById(R.id.txt_medida_altura);

        btn_enviar_dados = findViewById(R.id.btn_enviar_dados);

        this.loadElementsTexts();
    }

    private void loadElementsTexts() {
        lbl_titulo_main.setText(R.string.titulo_main);
        lbl_medida_peso.setText(R.string.label_medida_peso);
        lbl_medida_altura.setText(R.string.label_medida_altura);

        btn_enviar_dados.setText(R.string.label_botao_enviar_dados);
    }

    private Context getCurrentContext() {
        return this;
    }
}