package com.ngaounderetour.app.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.ngaounderetour.app.R;
import com.ngaounderetour.app.utils.NavigationHelper;

public class AProposActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_a_propos);

        NavigationHelper.configurerBarre(this, AProposActivity.class);
    }
}