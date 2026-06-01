package com.example.pedrapapeltesoura;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView txtPlacar, txtComputador, txtResultado;

    int pontosJogador = 0;
    int pontosComputador = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnPedra = findViewById(R.id.btnPedra);
        Button btnPapel = findViewById(R.id.btnPapel);
        Button btnTesoura = findViewById(R.id.btnTesoura);
        Button btnReiniciar = findViewById(R.id.btnReiniciar);

        txtPlacar = findViewById(R.id.txtPlacar);
        txtComputador = findViewById(R.id.txtComputador);
        txtResultado = findViewById(R.id.txtResultado);

        btnPedra.setOnClickListener(v -> jogar("Pedra"));

        btnPapel.setOnClickListener(v -> jogar("Papel"));

        btnTesoura.setOnClickListener(v -> jogar("Tesoura"));

        btnReiniciar.setOnClickListener(v -> {

            pontosJogador = 0;
            pontosComputador = 0;

            txtPlacar.setText("Jogador: 0 | Computador: 0");

            txtComputador.setText("Computador escolheu:");

            txtResultado.setText("Resultado");
            txtResultado.setTextColor(getResources().getColor(android.R.color.white));
        });
    }

    private void jogar(String escolhaJogador) {

        String[] opcoes = {"Pedra", "Papel", "Tesoura"};

        Random random = new Random();

        String escolhaComputador = opcoes[random.nextInt(3)];

        String emoji = "";

        if (escolhaComputador.equals("Pedra")) {
            emoji = "🪨";
        }
        else if (escolhaComputador.equals("Papel")) {
            emoji = "📄";
        }
        else {
            emoji = "✂️";
        }

        txtComputador.setText(
                "Computador escolheu: " +
                        emoji + " " + escolhaComputador
        );

        if (escolhaJogador.equals(escolhaComputador)) {

            txtResultado.setText("Empate!");
            txtResultado.setTextColor(
                    getResources().getColor(android.R.color.white)
            );

        }
        else if (
                (escolhaJogador.equals("Pedra") &&
                        escolhaComputador.equals("Tesoura")) ||

                        (escolhaJogador.equals("Papel") &&
                                escolhaComputador.equals("Pedra")) ||

                        (escolhaJogador.equals("Tesoura") &&
                                escolhaComputador.equals("Papel"))
        ) {

            txtResultado.setText("Você venceu!");
            txtResultado.setTextColor(
                    getResources().getColor(android.R.color.holo_green_light)
            );

            pontosJogador++;

        }
        else {

            txtResultado.setText("Você perdeu!");
            txtResultado.setTextColor(
                    getResources().getColor(android.R.color.holo_red_light)
            );

            pontosComputador++;
        }

        txtPlacar.setText(
                "Jogador: " + pontosJogador +
                        " | Computador: " + pontosComputador
        );
    }
}
