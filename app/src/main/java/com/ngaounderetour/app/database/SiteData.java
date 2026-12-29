package com.ngaounderetour.app.database;

import android.content.Context;
import com.ngaounderetour.app.R;

import com.ngaounderetour.app.models.SiteTouristique;

public class SiteData {

    public static void initialiser(Context context) {

        DatabaseHelper db = new DatabaseHelper(context);

        // Vérifier si les sites sont déjà enregistrés
        if (db.getTousLesSites().isEmpty()) {

            // Nos 10 sites.
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Les Bois de Mardoc",
                    "Une vaste forêt fictive offrant un cadre naturel idéal pour les promenades et la découverte de la biodiversité.",
                    "Ngaoundéré",
                    R.drawable.bois_mardoc,
                    "Randonnée, promenade et observation de la nature",
                    "Tous les jours : 08h00 - 17h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Lac de Nambara",
                    "Un lac fictif entouré de végétation, offrant un paysage paisible et un espace de détente pour les visiteurs.",
                    "Ngaoundéré",
                    R.drawable.lac_nambara,
                    "Balade, photographie et observation des oiseaux",
                    "Tous les jours : 07h00 - 18h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Cascades de Mavenga",
                    "Des cascades fictives entourées de rochers et de végétation, offrant un magnifique paysage naturel.",
                    "Ngaoundéré",
                    R.drawable.cascade_mavenga,
                    "Randonnée, photographie et découverte des cascades",
                    "Tous les jours : 08h00 - 17h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Mont Kézara",
                    "Une montagne fictive offrant un panorama exceptionnel sur les paysages environnants.",
                    "Ngaoundéré",
                    R.drawable.mont_kezara,
                    "Escalade, randonnée et photographie",
                    "Tous les jours : 07h00 - 16h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Village culturel de Bantara",
                    "Un village fictif consacré à la découverte des traditions, de l'artisanat et des pratiques culturelles locales.",
                    "Ngaoundéré",
                    R.drawable.village_bantara,
                    "Découverte culturelle, artisanat et spectacles traditionnels",
                    "Tous les jours : 08h00 - 18h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Réserve de N'Doria",
                    "Une réserve naturelle fictive destinée à la protection de la faune et de la flore.",
                    "Ngaoundéré",
                    R.drawable.reserve_ndoria,
                    "Observation des animaux, randonnée et photographie",
                    "Tous les jours : 06h00 - 17h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Grotte de Kalmé",
                    "Une grotte fictive aux formations rocheuses remarquables, idéale pour les amateurs de découverte.",
                    "Ngaoundéré",
                    R.drawable.grotte_kalme,
                    "Exploration guidée et photographie",
                    "Tous les jours : 09h00 - 16h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Jardin botanique de Wourndé",
                    "Un jardin fictif regroupant différentes espèces végétales dans un environnement paisible.",
                    "Ngaoundéré",
                    R.drawable.jardin_wournde,
                    "Promenade, botanique et découverte des plantes",
                    "Tous les jours : 08h00 - 18h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Chutes de Tchabal",
                    "Des chutes d'eau fictives situées dans un cadre naturel spectaculaire.",
                    "Ngaoundéré",
                    R.drawable.chutes_tchabal,
                    "Randonnée, baignade encadrée et photographie",
                    "Tous les jours : 08h00 - 17h00"
            ));
            db.ajouterSite(new SiteTouristique(
                    0,
                    "Palais traditionnel de Mbéka",
                    "Un palais fictif mettant en valeur l'histoire, l'architecture et les traditions d'une chefferie locale imaginaire.",
                    "Ngaoundéré",
                    R.drawable.palais_mbeka,
                    "Visite guidée, découverte historique et culturelle",
                    "Tous les jours : 09h00 - 17h00"
            ));

        }
        db.close();
    }
}