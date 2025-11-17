package com.example.teashop_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaCeai extends AppCompatActivity {

    TextView etMarca,etNrPlicuri,etExpirare,etIngredient,etMinute;
    Button btnAdauga;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_ceai);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etMarca=findViewById(R.id.etMarca);
        etNrPlicuri=findViewById(R.id.etPlicuri);
        etExpirare=findViewById(R.id.etExpirare);
        etIngredient=findViewById(R.id.etIngredient);
        etMinute=findViewById(R.id.etInfuzie);
        btnAdauga=findViewById(R.id.button);

        btnAdauga.setOnClickListener(new View.OnClickListener(){
            @Override
                public void onClick(View view){
                String marca=etMarca.getText().toString().trim();
                String plicuri=etNrPlicuri.getText().toString().trim();
                String expirare=etExpirare.getText().toString().trim();
                String ingredient=etIngredient.getText().toString().trim();
                String minute=etMinute.getText().toString().trim();

                if(marca.isEmpty() || plicuri.isEmpty() || expirare.isEmpty() || ingredient.isEmpty() || minute.isEmpty()){
                    Toast.makeText(AdaugaCeai.this,"Nu poti lasa niciun camp gol!",Toast.LENGTH_SHORT).show();
                }
                else {
                    String ceaiNou=ingredient;
                    Intent rezultat=new Intent();
                    rezultat.putExtra("ingredient", ingredient);

                    setResult(RESULT_OK,rezultat);
                    finish();
                }

             }
        });

        }
}
