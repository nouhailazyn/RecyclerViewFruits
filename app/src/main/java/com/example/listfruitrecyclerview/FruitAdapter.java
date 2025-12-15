package com.example.listfruitrecyclerview;

import android.content.Context;
/*
❓ Context c'est quoi ?
✔ C'est l'information sur l'environnement de l'application
✔ Contient : Resources, Activities, Services...
*/

import android.content.Intent;
/*
❓ Intent c'est quoi ?
✔ C'est un message entre composants Android
✔ Ici : entre MainActivity et DetailActivity
*/

import android.view.LayoutInflater;
/*
❓ LayoutInflater c'est quoi ?
✔ Outil qui transforme XML → objets View
*/

import android.view.View;
import android.view.ViewGroup;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
/*
❓ @NonNull c'est quoi ?
✔ Indique que la variable ne doit pas être null
*/

import androidx.recyclerview.widget.RecyclerView;

public class FruitAdapter extends RecyclerView.Adapter<FruitAdapter.ViewHolder> {
/*
❓ <FruitAdapter.ViewHolder> c'est quoi ?
✔ Type générique -> détermine le type du ViewHolder
✔ ViewHolder : classe interne spéciale pour l'Adapter
*/

    Context context;
    String[] fruitNames;
    int[] fruitImages;
    /*
    ❓ Pourquoi les mêmes variables que MainActivity ?
    ✔ Parce que l'Adapter doit connaître les données pour les afficher
    */

    public FruitAdapter(Context context, String[] fruitNames, int[] fruitImages) {
    /*
    ❓ Constructor c'est quoi ?
    ✔ Méthode spéciale qui porte le même nom que la classe
    ✔ S'exécute quand on crée un nouvel objet
    */
        this.context = context;
        /*
        ❓ this.context que signifie ?
        ✔ this : fait référence à la variable de la classe
        ✔ context : la variable qui vient de l'extérieur
        ✔ Signifie : la variable de la classe = la valeur reçue
        */
        this.fruitNames = fruitNames;
        this.fruitImages = fruitImages;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    /*
    ❓ onCreateViewHolder() c'est quoi ?
    ✔ Crée un nouveau ViewHolder (un template)
    ❓ Quand s'exécute-t-elle ?
    ✔ La première fois que RecyclerView doit afficher un nouvel élément
    */
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_fruit, parent, false);
        /*
        ❓ inflate() que fait-elle ?
        ✔ 1- Prend item_fruit.xml
        ✔ 2- Le transforme en View
        ✔ 3- parent : le RecyclerView
        ✔ 4- false : ne pas ajouter au parent maintenant
        */

        return new ViewHolder(view);
        /*
        ❓ Que retourne-t-elle ?
        ✔ Un nouveau ViewHolder avec la View à l'intérieur
        */
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    /*
    ❓ onBindViewHolder() c'est quoi ?
    ✔ Remplit le ViewHolder avec des données
    ❓ position c'est quoi ?
    ✔ Le numéro d'ordre de l'élément (0, 1, 2...)
    */
        holder.name.setText(fruitNames[position]);
        /*
        ❓ holder.name c'est quoi ?
        ✔ Le TextView qu'on a mémorisé dans ViewHolder
        ❓ fruitNames[position] ?
        ✔ Prend le texte à la position dans le tableau
        */
        holder.image.setImageResource(fruitImages[position]);
        /*
        ❓ setImageResource() c'est quoi ?
        ✔ Change l'image dans l'ImageView
        */

        holder.itemView.setOnClickListener(v -> {
        /*
        ❓ itemView c'est quoi ?
        ✔ C'est la View complète de l'élément (image + texte)
        ❓ v -> {} c'est quoi ?
        ✔ Expression lambda (nouveau depuis Java 8)
        ✔ v : la View sur laquelle on a cliqué
        */
            Intent intent = new Intent(context, DetailActivity.class);
            /*
            ❓ Nouvel Intent que signifie ?
            ✔ On dit : démarre une nouvelle Activity
            ❓ DetailActivity.class ?
            ✔ On spécifie l'Activity cible
            */

            intent.putExtra("fruitName", fruitNames[position]);
            /*
            ❓ putExtra() c'est quoi ?
            ✔ Ajoute des informations avec l'Intent
            ❓ "fruitName" c'est quoi ?
            ✔ La clé (key) pour récupérer les informations
            */
            intent.putExtra("fruitImage", fruitImages[position]);

            context.startActivity(intent);
            /*
            ❓ startActivity() c'est quoi ?
            ✔ Démarre la nouvelle Activity
            */
        });
    }

    @Override
    public int getItemCount() {
    /*
    ❓ getItemCount() c'est quoi ?
    ✔ Retourne le nombre d'éléments dans la liste
    */
        return fruitNames.length;
        /*
        ❓ length c'est quoi ?
        ✔ Nombre d'éléments dans le tableau
        */
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        /*
        ❓ static class c'est quoi ?
        ✔ Classe dans une classe
        ❓ static quel avantage ?
        ✔ Créé une seule fois et indépendant de l'Adapter
        */
        ImageView image;
        TextView name;
        /*
        ❓ Pourquoi des variables ici ?
        ✔ Pour ne pas utiliser findViewById() à chaque fois
        */

        public ViewHolder(@NonNull View itemView) {
        /*
        ❓ Constructor de ViewHolder ?
        ✔ S'exécute quand on crée un nouveau ViewHolder
        */
            super(itemView);
            /*
            ❓ super(itemView) c'est quoi ?
            ✔ On exécute d'abord le Constructor du parent
            */
            image = itemView.findViewById(R.id.fruitImage);
            /*
            ❓ findViewById() ici quelle différence avec onCreateViewHolder ?
            ✔ Ici : une seule fois dans le ViewHolder
            ✔ onCreateViewHolder : chaque fois qu'un ViewHolder est créé
            */
            name = itemView.findViewById(R.id.fruitName);
        }
    }
}