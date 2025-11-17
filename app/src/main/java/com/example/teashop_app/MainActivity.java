package com.example.teashop_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    Button btnAdauga;
    ArrayList<String> ceaiuri;
    ArrayAdapter<String> adapter;

    String ceaiSelectat= null;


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

        spinner=findViewById(R.id.spinner);
        btnAdauga=findViewById(R.id.btnAdaugaCeai);

        ceaiuri=new ArrayList<>();
        ceaiuri.add("Selecteaza ingredientul principal");
        ceaiuri.add("Menta");
        ceaiuri.add("Pere si caramel");
        ceaiuri.add("Portocale");
        ceaiuri.add("Lavanda");
        ceaiuri.add("Trandafiri");


        adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, ceaiuri);
        spinner.setAdapter(adapter);


        btnAdauga.setOnClickListener(view -> {
            Intent intent=new Intent(MainActivity.this, AdaugaCeai.class);
            startActivityForResult(intent, 100);
        });


    }

   public void onActivityResult(int reqCode, int rezultat, Intent data){
        super.onActivityResult(reqCode, rezultat, data);
        if(reqCode==100 && rezultat==RESULT_OK){
            String ceaiNou=data.getStringExtra("ingredient");
            ceaiuri.add(ceaiNou);
            adapter.notifyDataSetChanged();
        }
   }
}