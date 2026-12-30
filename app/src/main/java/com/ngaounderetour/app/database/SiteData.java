package com.ngaounderetour.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.ngaounderetour.app.R;
import com.ngaounderetour.app.database.DatabaseHelper;
import com.ngaounderetour.app.models.SiteTouristique;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SiteAdapter extends BaseAdapter {
    private final Context contexte;
    private final List<SiteTouristique> sites;

    public SiteAdapter(Context contexte) {
        this.contexte = contexte;
        DatabaseHelper db = new DatabaseHelper(contexte);
        sites = new ArrayList<>(db.getTousLesSites());
        db.close();
        // Même ordre que dans SiteData
        Collections.sort(sites, (a, b) -> Integer.compare(a.getId(), b.getId()));
    }

    @Override
    public int getCount() { return sites.size(); }

    @Override
    public Object getItem(int position) { return sites.get(position); }

    @Override
    public long getItemId(int position) { return sites.get(position).getId(); }

    @Override
    public View getView(int position, View vue, ViewGroup parent) {
        boolean nouvelle = vue == null;
        if (nouvelle) vue = LayoutInflater.from(contexte).inflate(R.layout.item_site, parent, false);

        SiteTouristique site = sites.get(position);
        ImageView image = vue.findViewById(R.id.image_site);
        TextView nom = vue.findViewById(R.id.nom_site);
        nom.setText(site.getNom());
        image.setImageResource(site.getImage());

        if (nouvelle) {
            vue.setAlpha(0f);
            vue.animate().alpha(1f).setDuration(400).start();
        }
        return vue;
    }
}