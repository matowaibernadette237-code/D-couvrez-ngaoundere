package com.ngaounderetour.app.activities;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.ngaounderetour.app.R;
import com.ngaounderetour.app.database.DatabaseHelper;
import com.ngaounderetour.app.models.SiteTouristique;

import java.util.ArrayList;

public class FavorisActivity extends Activity {

    private DatabaseHelper db;
    private ListView liste;
    private TextView vide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoris);
        db = new DatabaseHelper(this);
        liste = findViewById(R.id.listeFavoris);
        vide = findViewById(R.id.txtAucunFavori);
    }

    @Override
    protected void onResume() {
        super.onResume();
        afficherFavoris();
    }

    private void afficherFavoris() {
        final ArrayList<SiteTouristique> favoris = db.getTousLesFavoris();
        ArrayList<String> noms = new ArrayList<>();
        for (SiteTouristique site : favoris) {
            noms.add(site.getNom());
        }

        liste.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, noms));
        vide.setVisibility(favoris.isEmpty() ? View.VISIBLE : View.GONE);

        liste.setOnItemLongClickListener((parent, view, position, id) -> {
            SiteTouristique site = favoris.get(position);
            db.supprimerFavori(site.getId());
            Toast.makeText(this, site.getNom() + " retir\u00e9 des favoris",
                    Toast.LENGTH_SHORT).show();
            afficherFavoris();
            return true;
        });
    }
}