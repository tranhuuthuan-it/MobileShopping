package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    Button btnThoat;
    ListView lvDsSanPham;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        anhxa();
        hienthiListView();
        displayActionBar();
    }

    private void hienthiListView() {
        List<SanPham> dsSanPham = new ArrayList<>();
        dsSanPham.add(new SanPham(1,R.drawable.lg1,"Máy lạnh LG","V13API1","Giá 13.690.000",""));
        dsSanPham.add(new SanPham(2,R.drawable.aqua1,"Máy lạnh Aqua ","AQA-RV9QA","Giá 8.790.000", ""));
        dsSanPham.add(new SanPham(3,R.drawable.pana1,"Máy lạnh Panasonic ","CU/CS-XU9XKH-8","Giá 11.990.000",""));
        dsSanPham.add(new SanPham(4,R.drawable.daikin01,"Máy lạnh Daikin","ATKF25XVMV","Giá  11.340.000",""));
        dsSanPham.add(new SanPham(5,R.drawable.pana2,"Máy lạnh Panasonic ","CU/CS-XU12XKH-8","Giá 14.990.000",""));
        dsSanPham.add(new SanPham(6,R.drawable.daikin02,"Máy lạnh Daikin","FTKY25WMVMV","Giá  12.590.000",""));

        SanPhamAdapter SanPhamAdapter = new SanPhamAdapter(MainActivity.this, dsSanPham);
        lvDsSanPham.setAdapter(SanPhamAdapter);
        lvDsSanPham.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(MainActivity.this, ChitietSanPham.class);
                intent.putExtra("stt",dsSanPham.get(position).getStt());
                intent.putExtra("hinh", dsSanPham.get(position).getHinh());
                intent.putExtra("tenSP", dsSanPham.get(position).getTenSP());
                intent.putExtra("maSP", dsSanPham.get(position).getMaSP());
                intent.putExtra("giaSP", dsSanPham.get(position).getGiaSP());
                startActivity(intent);
            }
        });
    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        new MenuInflater(this).inflate(R.menu.menusanpham,menu);
        return super.onCreateOptionsMenu(menu);
    }
    private void anhxa() {
        btnThoat = findViewById(R.id.btnThoat);
        lvDsSanPham = findViewById(R.id.listview1);
        btnThoat.setOnClickListener(this);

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
        if (id == R.id.sanpham) {
            Intent it = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(it);
            return true;
        }else if(id == R.id.Lienhe) {
            Intent it = new Intent(MainActivity.this, LienHe.class);
            startActivity(it);
            return true;
        }else if(id == R.id.taikhoan) {
            Intent it = new Intent(MainActivity.this, TaiKhoan.class);
            startActivity(it);
            return true;

        } else if (id == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

        @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnThoat) {
            showExitConfirmationDialog();
        }
    }
    private void showExitConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Xác nhận");
        builder.setMessage("Có muốn thoát ứng dụng không?");
        builder.setPositiveButton("Có", new DialogInterface.OnClickListener(){
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Đóng ứng dụng khi người dùng chọn "Có"
                finish();
            }
        });
        builder.setNegativeButton("Không", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Không làm gì khi người dùng chọn "Không"
                dialog.dismiss();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }
}