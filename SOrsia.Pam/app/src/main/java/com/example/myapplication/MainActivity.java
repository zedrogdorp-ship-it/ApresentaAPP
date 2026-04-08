package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.meuappapresentaao.R;

public class MainActivity extends AppCompatActivity {
    public class mainActivity extends AppCompatActivity {

        private TextView txtMensagem;

        @SuppressLint("MissingInflatedId")
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            // Referências dos componentes
            Button btnAparecer = findViewById(R.id.btnAparecer);
            Button btnsumir = findViewById(R.id.btnSumir);
            txtMensagem = findViewById(R.id.TxtMensagem);

            // Botão Mostrar
            btnAparecer.setOnClickListener(view -> {
                txtMensagem.setVisibility(View.VISIBLE);
            });

            // Botão Ocultar
            btnsumir.setOnClickListener(view -> {
                txtMensagem.setVisibility(View.GONE);
            });
        }
    }
}