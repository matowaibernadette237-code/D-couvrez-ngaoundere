package com.ngaounderetour.app.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.ngaounderetour.app.R;
import com.ngaounderetour.app.utils.NavigationHelper;

public class ExplorerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explorer);

        NavigationHelper.configurerBarre(this, ExplorerActivity.class);
    }

    private void ouvrirDetailsSite(int siteId) {
        Intent intent = new Intent(this, DetailsSiteActivity.class);
        intent.putExtra("site_id", siteId);
        startActivity(intent);
    }
}