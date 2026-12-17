package com.example.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private CardView Card1,Card2,Card3,Card4,Card5,Card6,Card7,Card8,Card9,Card10,Card11,Card12,Card13,Card14,Card15,Card16,Card17,Card18;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //tittre
        this.setTitle("Your Doctor");

        //defenir les carde
        Card1 = (CardView) findViewById(R.id.card1);
        Card2 = (CardView) findViewById(R.id.card2);
        Card3 = (CardView) findViewById(R.id.card3);
        Card4 = (CardView) findViewById(R.id.card4);
        Card5 = (CardView) findViewById(R.id.card5);
        Card6 = (CardView) findViewById(R.id.card6);
        Card7 = (CardView) findViewById(R.id.card7);
        Card8 = (CardView) findViewById(R.id.card8);
        Card9 = (CardView) findViewById(R.id.card9);
        Card10 = (CardView) findViewById(R.id.card10);
        Card11 = (CardView) findViewById(R.id.card11);
        Card12 = (CardView) findViewById(R.id.card12);
        Card13 = (CardView) findViewById(R.id.card13);
        Card14 = (CardView) findViewById(R.id.card14);
        Card15 = (CardView) findViewById(R.id.card15);
        Card16 = (CardView) findViewById(R.id.card16);
        Card17 = (CardView) findViewById(R.id.card17);
     // ajouter les click
        Card1.setOnClickListener(this);
        Card2.setOnClickListener(this);
        Card3.setOnClickListener(this);
        Card4.setOnClickListener(this);
        Card5.setOnClickListener(this);
        Card6.setOnClickListener(this);
        Card7.setOnClickListener(this);
        Card8.setOnClickListener(this);
        Card9.setOnClickListener(this);
        Card10.setOnClickListener(this);
        Card11.setOnClickListener(this);
        Card12.setOnClickListener(this);
        Card13.setOnClickListener(this);
        Card14.setOnClickListener(this);
        Card15.setOnClickListener(this);
        Card16.setOnClickListener(this);
        Card17.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        Intent i;
        switch (v.getId()){
            case R.id.card1 : i= new Intent(this,dentiste.class); startActivity(i);break;
            case R.id.card2 : i= new Intent(this,cardio.class); startActivity(i);break;
            case R.id.card3 : i= new Intent(this,generaliste.class);startActivity(i); break;
            case R.id.card4 : i= new Intent(this,gastrologue.class);startActivity(i); break;
            case R.id.card5 : i= new Intent(this,gynecologue.class); startActivity(i);break;
            case R.id.card6 : i= new Intent(this,radiologue.class);startActivity(i); break;
            case R.id.card7 : i= new Intent(this,dermatologue.class); startActivity(i);break;
            case R.id.card8 : i= new Intent(this,neurologue.class); startActivity(i);break;
            case R.id.card9 : i= new Intent(this,pediatre.class); startActivity(i);break;
            case R.id.card10 : i= new Intent(this,allergologue.class); startActivity(i);break;
            case R.id.card11 : i= new Intent(this,psychiatre.class); startActivity(i);break;
            case R.id.card12 : i= new Intent(this,orl.class);startActivity(i); break;
            case R.id.card13 : i= new Intent(this,ophtal.class); startActivity(i);break;
            case R.id.card14 : i= new Intent(this,veterinaire.class);startActivity(i); break;
            case R.id.card15 : i= new Intent(this,rhumatologue.class); startActivity(i);break;
            case R.id.card16 : i= new Intent(this,chirurgien.class);startActivity(i); break;
            case R.id.card17 : i= new Intent(this,pneumologue.class);startActivity(i); break;
            default:break;


        }

    }
}