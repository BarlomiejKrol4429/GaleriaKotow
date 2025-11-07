package com.example.kot2;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    private Button button_prev;
    private Button button_next;
    private ImageView image_view;
    private ArrayList<Integer> lista;
    private EditText set_kot;
    private Switch switch1;
    private LinearLayout linearLayout;
    private int kot = 0;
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

        button_prev = findViewById(R.id.button_prev);
        button_next = findViewById(R.id.button_next);
        image_view = findViewById(R.id.image_view);
        lista = new ArrayList<>();
        set_kot = findViewById(R.id.set_kot);
        switch1 = findViewById(R.id.switch1);
        linearLayout = findViewById(R.id.main);
        lista.add(R.drawable.kot1);
        lista.add(R.drawable.kot2);
        lista.add(R.drawable.kot3);
        lista.add(R.drawable.kot4);

        button_prev.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        kot --;
                        if(kot == -1){
                            kot = lista.size()-1;
                        }
                        image_view.setImageResource(lista.get(kot));
                    }
                }
        );
        button_next.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        kot ++;
                        if(kot > lista.size()-1){
                            kot = 0;
                        }
                        image_view.setImageResource(lista.get(kot));
                    }
                }
        );
        set_kot.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void afterTextChanged(Editable editable) {

                    }

                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if(!charSequence.toString().isEmpty()){
                            int kotnr = Integer.parseInt(charSequence.toString());
                            if(kotnr > -1 && kotnr < lista.size()){

                                image_view.setImageResource(lista.get(kotnr));
                            }
                        }
                    }
                }
        );
        switch1.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if(compoundButton.isChecked()){
                            linearLayout.setBackgroundColor(Color.parseColor("#1565c0"));
                        }
                        else{
                            linearLayout.setBackgroundColor(Color.parseColor("#00796B"));
                        }
                    }
                }
        );
    }
}