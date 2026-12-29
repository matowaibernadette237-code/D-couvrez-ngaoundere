package com.ngaounderetour.app.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import com.ngaounderetour.app.models.SiteTouristique;
import android.database.Cursor;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ngaoundere_tour.db";
    private static final int DATABASE_VERSION = 1;

    //ajouter les constants
    private static final String TABLE_SITES = "sites_touristiques";
    private static final String COL_ID = "id";
    private static final String COL_NOM = "nom";
    private static final String COL_DESCRIPTION = "description";
    private static final String COL_LOCALISATION = "localisation";
    private static final String COL_IMAGE = "image";
    private static final String COL_ACTIVITES = "activites";
    private static final String COL_HORAIRES = "horaires";
    private static final String TABLE_FAVORIS = "favoris";
    private static final String COL_FAVORI_ID = "id";
    private static final String COL_FAVORI_SITE_ID = "site_id";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    //Methode permetta à SQLite de vérifier que chaque favori correspond bien à un site existant
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_TABLE_SITES = "CREATE TABLE " + TABLE_SITES + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOM + " TEXT NOT NULL, "
                + COL_DESCRIPTION + " TEXT, "
                + COL_LOCALISATION + " TEXT, "
                + COL_IMAGE + " INTEGER, "
                + COL_ACTIVITES + " TEXT, "
                + COL_HORAIRES + " TEXT"
                + ")";

        db.execSQL(CREATE_TABLE_SITES);
        String CREATE_TABLE_FAVORIS = "CREATE TABLE " + TABLE_FAVORIS + " ("
                + COL_FAVORI_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_FAVORI_SITE_ID + " INTEGER UNIQUE, "
                + "FOREIGN KEY(" + COL_FAVORI_SITE_ID + ") REFERENCES "
                + TABLE_SITES + "(" + COL_ID + ")"
                + ")";

        db.execSQL(CREATE_TABLE_FAVORIS);
    }

    //Enregistrement des sites
    public void ajouterSite(SiteTouristique site) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_NOM, site.getNom());
        values.put(COL_DESCRIPTION, site.getDescription());
        values.put(COL_LOCALISATION, site.getLocalisation());
        values.put(COL_IMAGE, site.getImage());
        values.put(COL_ACTIVITES, site.getActivites());
        values.put(COL_HORAIRES, site.getHoraires());

        db.insert(TABLE_SITES, null, values);

        db.close();
    }

    //Récupération des sites: c'est pour afficher les sites enregistrés dans l'application
    public ArrayList<SiteTouristique> getTousLesSites() {

        ArrayList<SiteTouristique> listeSites = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_SITES,
                null
        );

        if (cursor.moveToFirst()) {

            do {
                int id = cursor.getInt(0);
                String nom = cursor.getString(1);
                String description = cursor.getString(2);
                String localisation = cursor.getString(3);
                int image = cursor.getInt(4);
                String activites = cursor.getString(5);
                String horaires = cursor.getString(6);

                SiteTouristique site = new SiteTouristique(
                        id, nom, description, localisation,
                        image, activites, horaires
                );

                listeSites.add(site);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return listeSites;
    }

    //Recherche d'un site par son id
    public SiteTouristique getSiteParId(int id) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_SITES,
                null,
                COL_ID + "=?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null
        );

        SiteTouristique site = null;

        if (cursor.moveToFirst()) {

            site = new SiteTouristique(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4),
                    cursor.getString(5),
                    cursor.getString(6)
            );
        }

        cursor.close();
        db.close();

        return site;
    }

    // Ajouter un site aux favoris
    public void ajouterFavori(int siteId) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_FAVORI_SITE_ID, siteId);

        db.insertWithOnConflict(TABLE_FAVORIS, null, values, SQLiteDatabase.CONFLICT_IGNORE);

        db.close();
    }

    // Supprimer un site des favoris
    public void supprimerFavori(int siteId) {

        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(
                TABLE_FAVORIS,
                COL_FAVORI_SITE_ID + "=?",
                new String[]{String.valueOf(siteId)}
        );

        db.close();
    }

    // Vérifier si un site est déjà dans les favoris
    //Cette methode retourne true si le site est dans les favoris et false dans le cas conntraire
    public boolean estFavori(int siteId) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_FAVORIS,
                null,
                COL_FAVORI_SITE_ID + "=?",
                new String[]{String.valueOf(siteId)},
                null,
                null,
                null
        );

        boolean resultat = cursor.moveToFirst();

        cursor.close();
        db.close();

        return resultat;
    }

    // Afficher tous les sites favoris
    public ArrayList<SiteTouristique> getTousLesFavoris() {

        ArrayList<SiteTouristique> listeFavoris = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT s.* FROM " + TABLE_SITES + " s "
                        + "INNER JOIN " + TABLE_FAVORIS + " f "
                        + "ON s." + COL_ID + " = f." + COL_FAVORI_SITE_ID,
                null
        );

        if (cursor.moveToFirst()) {

            do {
                SiteTouristique site = new SiteTouristique(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getInt(4),
                        cursor.getString(5),
                        cursor.getString(6)
                );

                listeFavoris.add(site);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return listeFavoris;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}