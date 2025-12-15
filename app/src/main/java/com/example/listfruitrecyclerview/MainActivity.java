package com.example.listfruitrecyclerview;
/*
❓ package c'est quoi ?
✔ C'est l'adresse qui détermine l'emplacement de la classe
✔ Doit correspondre au chemin du fichier dans le projet
*/

import androidx.appcompat.app.AppCompatActivity;
/*
❓ Pourquoi on fait import ?
✔ Pour pouvoir utiliser les classes des autres
✔ AppCompatActivity : pour faire une Activity compatible avec Android ancien et nouveau
*/

import androidx.recyclerview.widget.LinearLayoutManager;
/*
❓ LinearLayoutManager c'est quoi ?
✔ C'est ce qui détermine comment afficher les éléments dans RecyclerView
✔ Linéaire (vertical/horizontal)
*/

import androidx.recyclerview.widget.RecyclerView;
/*
❓ RecyclerView ?
✔ La classe principale de la liste intelligente
*/

import android.os.Bundle;
/*
❓ Bundle c'est quoi ?
✔ C'est comme un HashMap de données
✔ Sauvegarde l'état de l'Activity (ex : rotation)
*/

public class MainActivity extends AppCompatActivity {
/*
❓ extends que signifie ?
✔ MainActivity hérite de AppCompatActivity
✔ Signifie : MainActivity = AppCompatActivity + plus
*/

    RecyclerView recyclerView;
    /*
    ❓ Qu'est-ce que cette ligne ?
    ✔ Déclaration d'une variable de type RecyclerView
    ❓ Pourquoi sans private ?
    ✔ Parce qu'on va l'utiliser seulement dans onCreate()
    */

    String[] fruits = {"Pomme", "Banane", "Orange", "Fraise", "Ananas"};
    /*
    ❓ String[] c'est quoi ?
    ✔ Tableau de textes
    ❓ Pourquoi Array et pas ArrayList ?
    ✔ 1- Simple pour le TP
    ✔ 2- Les données sont fixes (ne changent pas)
    */

    int[] fruitImages = {
            R.drawable.apple,
            R.drawable.banana3,
            /*
            ❓ R.drawable.pomme c'est quoi ?
            ✔ C'est un numéro (int) généré automatiquement par Android
            ✔ Chaque image dans res/drawable/ prend un numéro
            */
            R.drawable.orange,
            R.drawable.fraise,
            R.drawable.ananas2
    };

    @Override
    /*
    ❓ @Override c'est quoi ?
    ✔ Indique qu'on va redéfinir une méthode existante dans le parent
    */
    protected void onCreate(Bundle savedInstanceState) {
    /*
    ❓ onCreate() c'est quoi ?
    ✔ Première méthode exécutée quand l'Activity est chargée
    ❓ protected que signifie ?
    ✔ Signifie : accessible dans cette classe et ses sous-classes
    ❓ Bundle savedInstanceState ?
    ✔ Informations de l'Activity qui pourraient être sauvegardées
    */
        super.onCreate(savedInstanceState);
        /*
        ❓ super.onCreate() c'est quoi ?
        ✔ On exécute d'abord le onCreate() du parent
        ✔ Doit être la première ligne
        */

        setContentView(R.layout.activity_main);
        /*
        ❓ setContentView() c'est quoi ?
        ✔ Lie l'Activity avec son layout
        ❓ R.layout.activity_main c'est quoi ?
        ✔ C'est le numéro qui représente activity_main.xml
        */

        recyclerView = findViewById(R.id.recyclerViewFruits);
        /*
        ❓ findViewById() c'est quoi ?
        ✔ Cherche l'élément dans le XML par son id et nous le donne en Java
        */

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        /*
        ❓ setLayoutManager() c'est quoi ?
        ✔ Donne à RecyclerView la méthode d'affichage
        ❓ new LinearLayoutManager(this) ?
        ✔ this -> MainActivity (Context)
        ✔ LinearLayoutManager -> affichage linéaire vertical
        */

        FruitAdapter adapter = new FruitAdapter(this, fruits, fruitImages);
        /*
        ❓ FruitAdapter c'est quoi ?
        ✔ C'est l'intermédiaire entre les données et le RecyclerView
        ❓ this ?
        ✔ On envoie MainActivity (comme Context)
        */

        recyclerView.setAdapter(adapter);
        /*
        ❓ setAdapter() c'est quoi ?
        ✔ Lie l'Adapter avec le RecyclerView
        ✔ À partir de là, RecyclerView commence à demander des données à l'Adapter
        */
    }
}