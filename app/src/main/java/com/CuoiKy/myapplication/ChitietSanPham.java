package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

public class ChitietSanPham extends AppCompatActivity {
    TextView txtTieude , txtGiaSP , txtNoiDung , txthieuSP;
    ImageView tvbia;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chitiet_san_pham);
        displayActionBar();

        int stt = getIntent().getIntExtra("stt",0);
        int hinh = getIntent().getIntExtra("hinh" , 0);
        String tenSP = getIntent().getStringExtra("tenSP");
        String giaSP = getIntent().getStringExtra("giaSP");
        String hieuSP = getIntent().getStringExtra("maSP");
        tvbia = findViewById(R.id.imageView2);

        String[] ds = getResources().getStringArray(R.array.mang);
        txtTieude = findViewById(R.id.txtTieude02);
        txtGiaSP = findViewById(R.id.txtgiaSP02);
        txthieuSP = findViewById(R.id.txthieuSP02);
        txtNoiDung = findViewById(R.id.txtNoiDung);

        txtTieude.setText(tenSP.toString());
        txtGiaSP.setText(giaSP.toString());
        txthieuSP.setText(hieuSP.toString());
        txtNoiDung.setText(ds[stt-1]);
        tvbia.setImageResource(hinh);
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
        if (id == R.id.LG) {
            Intent it = new Intent(ChitietSanPham.this, MainActivity2.class);
            startActivity(it);
            return true;
        }else if(id == R.id.Aqua) {
                Intent it = new Intent(ChitietSanPham.this, MainActivity2.class);
                startActivity(it);
                return true;
        }else if(id == R.id.PanaSonic) {
            Intent it = new Intent(ChitietSanPham.this, MainActivity2.class);
            startActivity(it);
            return true;
        }else if(id == R.id.DaiKin) {
            Intent it = new Intent(ChitietSanPham.this, MainActivity2.class);
            startActivity(it);
            return true;

        } else if (id == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        new MenuInflater(this).inflate(R.menu.menu,menu);
        return super.onCreateOptionsMenu(menu);
    }
}