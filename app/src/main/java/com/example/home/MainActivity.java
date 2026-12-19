package com.example.home;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.IdRes;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle(R.string.app_name);

        bind(R.id.card1, dentiste.class);
        bind(R.id.card2, cardio.class);
        bind(R.id.card3, generaliste.class);
        bind(R.id.card4, gastrologue.class);
        bind(R.id.card5, gynecologue.class);
        bind(R.id.card6, radiologue.class);
        bind(R.id.card7, dermatologue.class);
        bind(R.id.card8, neurologue.class);
        bind(R.id.card9, pediatre.class);
        bind(R.id.card10, allergologue.class);
        bind(R.id.card11, psychiatre.class);
        bind(R.id.card12, orl.class);
        bind(R.id.card13, ophtal.class);
        bind(R.id.card14, veterinaire.class);
        bind(R.id.card15, rhumatologue.class);
        bind(R.id.card16, chirurgien.class);
        bind(R.id.card17, pneumologue.class);
    }

    private void bind(@IdRes int id, Class<? extends ClinicMapActivity> destination) {
        findViewById(id).setOnClickListener(view -> startActivity(new Intent(this, destination)));
    }
}
