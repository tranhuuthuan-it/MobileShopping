package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

public class LienHe extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lien_he);

        displayActionBar();
    }
    private void displayActionBar() {
        ActionBar acb= getSupportActionBar();
        acb.setTitle("Máy Lạnh Mùa Đông");
        acb.setSubtitle("Hữu Thuận & Nhựt Tân");
        acb.setIcon(R.drawable.logo);
        acb.setDisplayHomeAsUpEnabled(true);
        acb.setDisplayShowHomeEnabled(true);
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
         if (id == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}