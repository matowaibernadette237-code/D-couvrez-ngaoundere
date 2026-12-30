package com.ngaounderetour.app.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;

import com.ngaounderetour.app.R;
import com.ngaounderetour.app.adapters.SiteAdapter;

public class ExplorerActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explorer);

        GridView grille = findViewById(R.id.grille_sites);
        grille.setNumColumns(getResources().getConfiguration().screenWidthDp >= 600 ? 2 : 1);
        grille.setAdapter(new SiteAdapter(this));

        // Ouvre la fiche (partie du membre 3) avec l'identifiant du site
        grille.setOnItemClickListener((parent, vue, position, id) -> {
            Intent intent = new Intent();
            intent.setClassName(this, "com.ngaounderetour.app.activities.DetailSiteActivity");
            intent.putExtra("id", (int) id);
            startActivity(intent);
        });
    }
}