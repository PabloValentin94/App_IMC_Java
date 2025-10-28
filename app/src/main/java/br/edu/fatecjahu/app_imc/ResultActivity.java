package br.edu.fatecjahu.app_imc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.MessageFormat;

public class ResultActivity extends AppCompatActivity {

    TextView lbl_dados, lbl_parametros, lbl_tabela, lbl_classificacao, lbl_recomendacao;

    TextView lbl_resultado_classificacao, lbl_resultado_recomendacao;

    Button btn_voltar;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        this.setupElementsReferences();

        btn_voltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        Bundle params = getIntent().getExtras();

        Double peso = params.getDouble("PESO");
        Double altura = params.getDouble("ALTURA");

        Double imc = calculateImc(peso, altura);

        String classificacao = getClassification(imc);
        String recomendacao = getRecommendation(imc);

        lbl_parametros.setText(MessageFormat.format("{0} {1}     {2} {3}", getString(R.string.label_medida_peso), peso, getString(R.string.label_medida_altura), altura));

        lbl_resultado_classificacao.setText(classificacao);
        lbl_resultado_recomendacao.setText(recomendacao);
    }

    private Double calculateImc(Double peso, Double altura) {
        return peso / (altura * altura);
    }

    private String getClassification(Double imc) {
        String value = "";

        if (imc < 19) {
            value = "Abaixo do Peso.";

            lbl_resultado_classificacao.setBackgroundColor(getColor(R.color.abaixo_peso));
        }
        else if (imc >= 19 && imc < 25) {
            value = "Peso Ideal.";

            lbl_resultado_classificacao.setBackgroundColor(getColor(R.color.peso_ideal));
        }
        else if (imc >= 25 && imc < 30) {
            value = "Acima do peso.";

            lbl_resultado_classificacao.setBackgroundColor(getColor(R.color.sobrepeso));
        }
        else if (imc >= 30 && imc < 35) {
            value = "Obesidade I.";

            lbl_resultado_classificacao.setBackgroundColor(getColor(R.color.obesidade_grau_I));
        }
        else if (imc >= 35 && imc < 40) {
            value = "Obesidade II.";

            lbl_resultado_classificacao.setBackgroundColor(getColor(R.color.obesidade_grau_II));
        }
        else {
            value = "Obesidade III.";

            lbl_resultado_classificacao.setBackgroundColor(getColor(R.color.obesidade_grau_III));
        }

        return value;
    }

    private String getRecommendation(Double imc) {
        String value = "";

        if (imc >= 19 && imc < 25) {
            value = "Nenhum risco de saúde! Nada a declarar.";

            lbl_resultado_recomendacao.setBackgroundColor(getColor(R.color.sem_risco_saude));
        }
        else {
            if (imc < 19) {
                value = "Médio risco de saúde! Ganhe um pouco de peso.";
            }
            else if (imc >= 25 && imc < 30) {
                value = "Médio risco de saúde! Perca um pouco de peso.";
            }
            else {
                value = "Alto risco de saúde! Perca peso ou procure ajuda especializada.";
            }

            lbl_resultado_recomendacao.setBackgroundColor(getColor(R.color.com_risco_saude));
        }

        return value;
    }

    private void setupElementsReferences() {
        lbl_dados = findViewById(R.id.lbl_dados);
        lbl_parametros = findViewById(R.id.lbl_parametros);

        lbl_tabela = findViewById(R.id.lbl_tabela);

        lbl_classificacao = findViewById(R.id.lbl_classificacao);
        lbl_resultado_classificacao = findViewById(R.id.lbl_resultado_classificacao);

        lbl_recomendacao = findViewById(R.id.lbl_recomendacao);
        lbl_resultado_recomendacao = findViewById(R.id.lbl_resultado_recomendacao);

        btn_voltar = findViewById(R.id.btn_voltar);

        this.loadElementsTexts();
    }

    private void loadElementsTexts() {
        lbl_dados.setText(R.string.label_dados);
        lbl_tabela.setText(R.string.label_tabela);
        lbl_classificacao.setText(R.string.label_classificacao);
        lbl_recomendacao.setText(R.string.label_recomendacao);

        lbl_parametros.setText(MessageFormat.format("{0} {1}", getString(R.string.label_medida_peso), getString(R.string.label_medida_altura)));

        btn_voltar.setText(R.string.label_botao_voltar);
    }
}