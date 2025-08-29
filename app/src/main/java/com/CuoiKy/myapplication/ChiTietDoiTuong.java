package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ChiTietDoiTuong extends AppCompatActivity {
    TextView tv1, tv2;
    ImageView iv;
    Button btn;
    List<DoiTuong> dsdt = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_doi_tuong);
        displayActionBar();

        tv1 = findViewById(R.id.dtTenDT);
        tv2 = findViewById(R.id.dtNoiDung);
        iv = findViewById(R.id.dtHINH012);
        btn = findViewById(R.id.btnQUAYLAI);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        int vt = getIntent().getIntExtra("vitri",0);
        dsdt = (List<DoiTuong>) getIntent().getSerializableExtra("dsdt");

        tv1.setText(dsdt.get(vt).getTendt().toString());
        iv.setImageResource(dsdt.get(vt).getHinh());
        tv2.setText(dsdt.get(vt).getChitietND().toString());
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo){
        super.onCreateContextMenu(menu ,v,menuInfo);
        for (int i=0;i<dsdt.size();i++) {
            menu.add(0, i, i, dsdt.get(i).getTendt().toString());
        }
    }
    @Override
    public boolean onContextItemSelected(MenuItem item)
    {
        iv.setImageResource(dsdt.get(item.getItemId()).getHinh());
        tv1.setText(dsdt.get(item.getItemId()).getTendt().toString());

        return true;
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        new MenuInflater(this).inflate(R.menu.menuchucnang,menu);
        return super.onCreateOptionsMenu(menu);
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
        if (id == R.id.Xoa) {
            Intent it = new Intent(this, Xoa.class);
            startActivity(it);
            return true;
        } else if (id == R.id.Sua) {
            Intent it = new Intent(this, Sua.class);
            startActivity(it);
            return true;
        } else if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.Them) {
            Intent it = new Intent(this, Them.class);
            startActivity(it);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}