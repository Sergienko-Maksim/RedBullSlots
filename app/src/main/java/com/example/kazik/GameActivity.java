package com.example.kazik;

import static java.lang.Thread.sleep;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.kazik.databinding.ActivityGameBinding;
import com.google.android.material.card.MaterialCardView;

import java.util.Random;

public class GameActivity extends AppCompatActivity {

    public static Intent newIntent(Context context){
        return new Intent(context, GameActivity.class);
    }

    private ActivityGameBinding binding;

    private Random random;

    private MediaPlayer mPlayer;

    private MediaPlayer mPlayerSliv;

    private UserDataBase db = UserDataBase.newInstance(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGameBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

         int[][] lootka = new int[5][4];

         binding.kapital.setText(db.userDao().get().getBalik()+"");

        binding.dep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ") ||
                        Long.parseLong(String.valueOf(binding.stavka.getText()))>0){

                    mPlayer = MediaPlayer.create(GameActivity.this, R.raw.ruchka);

                    mPlayer.start();

                    try {
                        sleep(700);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    check();

                    Handler handler = new Handler(new Handler.Callback() {
                        @Override
                        public boolean handleMessage(@NonNull Message message) {
                            if(message.what<22){
                                MaterialCardView cardView = new MaterialCardView(binding.getRoot().getContext());
                                cardView.setStrokeWidth(2);
                                cardView.setMinimumWidth(80);
                                cardView.setMinimumHeight(80);

                                ImageView imageView = new ImageView(binding.getRoot().getContext());

                                imageView.setMaxWidth(80);
                                imageView.setMaxWidth(80);

                                int id;

                                int rand = random.nextInt(5);

                                if(rand==0){
                                    id=R.drawable.vinograd;
                                }
                                else if(rand==1){
                                    id=R.drawable.apelsin;
                                }
                                else if(rand==2){
                                    id=R.drawable.banana;
                                }
                                else if(rand==3){
                                    id=R.drawable.seven;
                                }
                                else{
                                    id=R.drawable.redbull;
                                }

                                Drawable drawable = ContextCompat.getDrawable(binding.getRoot().getContext(), id);

                                imageView.setImageDrawable(drawable);

                                cardView.addView(imageView);

                                ViewGroup.MarginLayoutParams layoutParams
                                        = new ViewGroup.MarginLayoutParams(225,225);
                                layoutParams.setMargins(5,5,5,5);

                                cardView.setLayoutParams(layoutParams);


                                cardView.setStrokeColor(getResources().getColor(R.color.black));
                                binding.grid.addView(cardView);
                                lootka[message.what/4][message.what%4]=rand;
                            }
                            else{
                                binding.grid.removeAllViews();
                            }

                            return true;

                        }
                    });


                    Handler handler2 = new Handler(new Handler.Callback() {
                        @Override
                        public boolean handleMessage(@NonNull Message message) {
                            long kapital = Long.parseLong(String.valueOf(binding.kapital.getText()));
                            double p;
                            long stavka;

                            if(String.valueOf(binding.stavka.getText()).equals("ЖОПА")
                                    || String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                                stavka = kapital;
                            }
                            else{
                                stavka = Long.parseLong(String.valueOf(binding.stavka.getText()));
                            }

                            if(message.what > 1){
                                p = stavka*message.what/120;
                            }
                            else {
                                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА")
                                        || String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                                    p=0;
                                    binding.kapital.setText("0");
                                }
                                else{
                                    p = stavka/120 * (-1);
                                }
                            }
                            binding.kapital.setText((long)(kapital+p) + "");
                            return true;
                        }
                    });

                    Handler handler3 = new Handler(new Handler.Callback() {
                        @Override
                        public boolean handleMessage(@NonNull Message message) {
                            binding.coaf.setVisibility(TextView.VISIBLE);
                            return true;
                        }
                    });

                    Handler handler4 = new Handler(new Handler.Callback() {
                        @Override
                        public boolean handleMessage(@NonNull Message message) {
                            binding.coaf.setVisibility(TextView.INVISIBLE);
                            return true;
                        }
                    });

                    Handler handler5 = new Handler(new Handler.Callback() {
                        @Override
                        public boolean handleMessage(@NonNull Message message) {
                            User user = db.userDao().get();

                            long stavka;

                            if(String.valueOf(binding.stavka.getText()).equals("ЖОПА")
                                    || String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                                stavka = Long.parseLong(String.valueOf(binding.kapital.getText()));
                            }
                            else{
                                stavka = Long.parseLong(String.valueOf(binding.stavka.getText()));
                            }



                            long kapital=user.getBalik();

                            if(message.what==1){
                                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА")
                                        || String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                                    binding.coaf.setTextSize(60);
                                    binding.coaf.setText("x0 МЫ УЖЕ ВЫЕЗЖАЕМ");
                                }
                                else{
                                    binding.coaf.setTextSize(80);
                                    binding.coaf.setText("x0       ЛОХ");
                                }

                                mPlayerSliv = MediaPlayer.create(GameActivity.this, R.raw.loh);
                                kapital-=stavka;
                            }
                            else{
                                binding.coaf.setTextSize(80);
                                binding.coaf.setText("x"+message.what);
                                mPlayerSliv = MediaPlayer.create(GameActivity.this, R.raw.moneti);
                                if(message.what>4){
                                    binding.coaf.setTextSize(60);
                                    binding.coaf.setText("x"+message.what + "    ЛОХ. А ТЫ ХОТЕЛ СЛОВА ПОДДЕРЖКИ УСЛЫШАТЬ?");
                                    mPlayerSliv = MediaPlayer.create(GameActivity.this, R.raw.moneyjackpot);
                                }
                                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА")
                                        || String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                                   binding.stavka.setText(String.valueOf(stavka2));
                                }
                                kapital+=stavka*message.what;
                            }

                            mPlayerSliv.start();

                            db.userDao().delete(user);
                            user.setBalik(kapital);
                            db.userDao().insert(user);

                            return true;
                        }
                    });




                    new Thread(new Runnable() {
                        @Override
                        public void run() {

                            MediaPlayer mediaPlayerSlots = MediaPlayer.create(GameActivity.this, R.raw.sloti);

                            mediaPlayerSlots.start();

                            for (int i = 0; i < 20; i++) {
                             handler.sendEmptyMessage(26);
                                for (int j=0; j < 20; j++) {
                                    random = new Random();
                                    handler.sendEmptyMessage(j);
                                }
                                try {
                                    sleep(100);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                            }

                            mediaPlayerSlots.pause();

                            double coaf = 1;

                            StringBuilder sb = new StringBuilder();


                            for (int i = 0; i < 5; i++) {
                                for (int j = 0; j < 4; j++) {
                                    sb.append(lootka[i][j] + "");
                                }
                                sb.append("\n");
                                }


                            Log.d("Game Activity", sb.toString());

                            for (int i = 0; i < 5; i++) {
                                if(lootka[i][0]==lootka[i][1] && lootka[i][2]==lootka[i][1]){
                                    coaf*=2;
                                    if(lootka[i][1]==3 || lootka[i][1]==4){
                                        coaf*=1.5;
                                    }
                                }
                                if(lootka[i][1]==lootka[i][2] && lootka[i][3]==lootka[i][1]){
                                    coaf*=2;
                                    if(lootka[i][1]==3 || lootka[i][1]==4){
                                        coaf*=1.5;
                                    }
                                }

                            }

                            for (int i = 0; i < 4; i++) {
                                if(lootka[0][i]==lootka[1][i] && lootka[1][i]==lootka[2][i]){
                                    coaf*=2;
                                    if(lootka[2][i]==3 || lootka[2][i]==4){
                                        coaf*=1.5;
                                    }
                                }
                                if(lootka[1][i]==lootka[2][i] && lootka[3][i]==lootka[2][i]){
                                    coaf*=2;
                                    if(lootka[2][i]==3 || lootka[2][i]==4){
                                        coaf*=1.5;
                                    }
                                }
                                if(lootka[2][i]==lootka[3][i] && lootka[3][i]==lootka[4][i]){
                                    coaf*=2;
                                    if(lootka[2][i]==3 || lootka[2][i]==4){
                                        coaf*=1.5;
                                    }
                                }

                            }

                            Log.d("Game Activity", coaf + " ");


                            int banana=0;
                            int vinograd=0;
                            int apelsin=0;
                            int redbull=0;
                            int seven=0;

                            for (int i = 0; i < 5; i++) {
                                for (int j = 0; j < 4; j++) {
                                    if(lootka[i][j]==0){
                                        vinograd++;
                                    }
                                    else if(lootka[i][j]==1){
                                        apelsin++;
                                    }
                                    else if(lootka[i][j]==2){
                                        banana++;
                                    }
                                    else if(lootka[i][j]==3){
                                        seven++;
                                    }
                                    else {
                                        redbull++;
                                    }
                                }
                            }


                            if(banana>7){
                                coaf*=2;
                            }
                            if(vinograd>7){
                                coaf*=2;
                            }
                            if(apelsin>7){
                                coaf*=2;
                            }
                            if(redbull>5){
                                coaf*=2.5;
                            }
                            if(seven>5){
                                coaf*=2.5;
                            }



                            handler5.sendEmptyMessage((int)coaf);

                            handler3.sendEmptyMessage(-1);

                            for (int i = 0; i < 120; i++) {
                                try {
                                    sleep(20);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                handler2.sendEmptyMessage((int)coaf);
                            }


                           handler4.sendEmptyMessage(0);

                            mPlayerSliv.pause();
                        }
                    }).start();


                }
            }
        });


        binding.minus1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka=Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                if(stavka-1>0){
                    stavka-=1;
                    binding.stavka.setText(stavka + "");
                    check();
                }
            }
        });



        binding.minus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                if(stavka-10>0){
                    stavka-=10;
                    binding.stavka.setText(stavka + "");
                    check();
                }
            }
        });

        binding.minus100.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                if(stavka-100>0){
                    stavka-=100;
                    binding.stavka.setText(stavka + "");
                    check();
                }
            }
        });



        binding.minus1000.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                if(stavka-1000>0){
                    stavka-=1000;
                    binding.stavka.setText(stavka + "");
                    check();
                }
            }
        });

        binding.minus10000.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                if(stavka-10000>0){
                    stavka-=10000;
                    binding.stavka.setText(stavka + "");
                    check();
                }
            }
        });


        MediaPlayer mediaPlayer = MediaPlayer.create(GameActivity.this, R.raw.oplata);


        binding.plus1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mediaPlayer.start();
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                    stavka+=1;
                    binding.stavka.setText(stavka + "");
                    check();
            }
        });


        binding.plus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mediaPlayer.start();
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                stavka+=10;
                binding.stavka.setText(stavka + "");
                check();
            }
        });


        binding.plus100.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mediaPlayer.start();
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                stavka+=100;
                binding.stavka.setText(stavka + "");
                check();
            }
        });


        binding.plus1000.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mediaPlayer.start();
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                     stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                stavka+=1000;
                binding.stavka.setText(stavka + "");
                check();
            }
        });

        binding.plus10000.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mediaPlayer.start();
                long stavka;
                if(String.valueOf(binding.stavka.getText()).equals("ЖОПА") ||
                        String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
                    stavka=stavka2;
                }
                else{
                    stavka= Long.parseLong(String.valueOf(binding.stavka.getText()));
                }
                stavka+=10000;
                binding.stavka.setText(stavka + "");
                check();
            }
        });



        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(GameActivity.this, MainActivity.class));
                finish();
            }
        });


    }

    private void check(){
        long stavka;
        if(String.valueOf(binding.stavka.getText()).equals("ЖОПА")
                || String.valueOf(binding.stavka.getText()).equals("МАТЬ")){
            stavka = stavka2;
        }
          else{
             stavka = Long.parseLong(String.valueOf(binding.stavka.getText()));
        }

        long kapital = (long)Long.parseLong(String.valueOf(binding.kapital.getText()));
        if(stavka>kapital){
            stavka2 = stavka;
            binding.stavka.setText("ЖОПА");

        }
        if(stavka>kapital*1.5){
            binding.stavka.setText("МАТЬ");
        }
    }

    long stavka2;

}