package com.ngaounderetour.app.utils;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.ngaounderetour.app.MainActivity;
import com.ngaounderetour.app.R;
import com.ngaounderetour.app.activities.AProposActivity;
import com.ngaounderetour.app.activities.ExplorerActivity;
import com.ngaounderetour.app.activities.FavorisActivity;

public final class NavigationHelper {

    private NavigationHelper() {}

    public static void configurerBarre(Activity activity, Class<?> activiteCourante) {
        lier(activity, R.id.nav_accueil, MainActivity.class, activiteCourante);
        lier(activity, R.id.nav_explorer, ExplorerActivity.class, activiteCourante);
        lier(activity, R.id.nav_favoris, FavorisActivity.class, activiteCourante);
        lier(activity, R.id.nav_a_propos, AProposActivity.class, activiteCourante);
    }

    private static void lier(Activity activity, int viewId, Class<?> cible, Class<?> courante) {
        View view = activity.findViewById(viewId);
        if (view == null) return;

        view.setOnClickListener(v -> {
            if (cible.equals(courante)) return;
            Intent intent = new Intent(activity, cible);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            activity.startActivity(intent);
        });
    }
}
