package com.ngaounderetour.app.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.ngaounderetour.app.R;

public class DetailsSiteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_site);

        int siteId = getIntent().getIntExtra("site_id", -1);
        // TODO: charger les informations du site correspondant à siteId depuis database/models
    }
}