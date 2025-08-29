package com.CuoiKy.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class SanPhamAdapter extends BaseAdapter{
    Context context;
    List<SanPham> dsSanPham;

    public SanPhamAdapter(Context context, List<SanPham> dsSanPham) {
        this.context = context;
        this.dsSanPham = dsSanPham;
    }

    @Override
    public int getCount() {
        if (dsSanPham.size()>0 && !dsSanPham.isEmpty())
            return dsSanPham.size();
        return 0;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {
        if (view == null)
            view = LayoutInflater.from(context).inflate(R.layout.giaodien_listview,parent,false);
        TextView gdName = view.findViewById(R.id.gdName);
        TextView gdmaSP = view.findViewById(R.id.gdmaSP);
        TextView gdGiaSP = view.findViewById(R.id.gdGiaSP);
        ImageView imageView = view.findViewById(R.id.imageView);

        imageView.setImageResource(dsSanPham.get(position).getHinh());
        gdName.setText(String.valueOf(dsSanPham.get(position).getTenSP()));
        gdmaSP.setText(String.valueOf(dsSanPham.get(position).getMaSP()));
        gdGiaSP.setText(String.valueOf(dsSanPham.get(position).getGiaSP()));
        return view;
    }
}
