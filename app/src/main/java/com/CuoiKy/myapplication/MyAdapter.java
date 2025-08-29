package com.CuoiKy.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class MyAdapter extends BaseAdapter {
    public MyAdapter(Context context, List<DoiTuong> dsdt) {
        this.context = context;
        this.dsdt = dsdt;
    }

    Context context;
    List<DoiTuong> dsdt;

    @Override
    public int getCount() {
        if ((dsdt.size()>0) && (!dsdt.isEmpty()))
            return dsdt.size();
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
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView==null)
             convertView= LayoutInflater.from(context).inflate(R.layout.giaodien_girlview,parent,false);
        TextView txt1 =convertView.findViewById(R.id.gvTenSP);
        TextView txt2 =convertView.findViewById(R.id.gvGiaSP);
        ImageView img1=convertView.findViewById(R.id.gvHINH);
        txt1.setText(dsdt.get(position).getTendt().toString());
        txt2.setText(dsdt.get(position).getGiadt().toString());
        img1.setImageResource(dsdt.get(position).getHinh());
        return convertView;
    }
}
