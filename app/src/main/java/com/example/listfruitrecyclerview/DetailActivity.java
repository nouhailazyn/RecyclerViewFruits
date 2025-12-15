package com.example.listfruitrecyclerview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {
/*
❓ Pourquoi le même parent ?
✔ Parce que c'est une Activity normale
*/

    ImageView detailImage;
    TextView detailName;
    /*
    ❓ Mêmes noms que dans MainActivity ?
    ✔ Non, ici detailImage et detailName
    ✔ Pour les détails, pas pour la liste
    */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        /*
        ❓ activity_detail c'est quoi ?
        ✔ Le layout des détails
        */

        detailImage = findViewById(R.id.detailImage);
        detailName = findViewById(R.id.detailName);
        /*
        ❓ Même processus ?
        ✔ Oui, mais avec des éléments différents
        */

        String name = getIntent().getStringExtra("fruitName");
        /*
        ❓ getIntent() c'est quoi ?
        ✔ Retourne l'Intent qui nous a amenés ici
        ❓ getStringExtra() ?
        ✔ Récupère le texte avec la clé "fruitName"
        */
        int image = getIntent().getIntExtra("fruitImage", 0);
        /*
        ❓ getIntExtra() ?
        ✔ Récupère l'int avec la clé "fruitImage"
        ❓ 0 c'est quoi ?
        ✔ Valeur par défaut si la clé n'est pas trouvée
        */

        detailName.setText(name);
        /*
        ❓ Lie le texte ?
        ✔ Oui, le texte qui nous est venu de MainActivity
        */
        detailImage.setImageResource(image);
        /*
        ❓ Même processus ?
        ✔ Oui, on change l'image
        */
    }
}