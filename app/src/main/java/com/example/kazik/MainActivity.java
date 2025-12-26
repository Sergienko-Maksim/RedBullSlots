package com.example.kazik;

import static java.lang.Thread.sleep;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.kazik.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        UserDataBase db = UserDataBase.newInstance(this);

        if(db.userDao().get()==null){
            db.userDao().insert(new User(1, 40000, "loh"));
            binding.balik.setText("0");
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            binding.FRIBEEET.setVisibility(TextView.VISIBLE);
            binding.balik.setText("40000");
        }
        else{
            binding.balik.setText(String.valueOf(db.userDao().get().getBalik()));
        }

        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                binding.FRIBEEET.setVisibility(TextView.INVISIBLE);
            }
        });

        binding.loh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if((db.userDao().get().getBalik()>0)){
                    startActivity(GameActivity.newIntent(MainActivity.this));
                }
                else{
                    binding.netBabla.setVisibility(TextView.VISIBLE);
                }

            }
        });

        binding.backLoh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                binding.netBabla.setVisibility(TextView.INVISIBLE);
            }
        });



    }
}