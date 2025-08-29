package com.CuoiKy.myapplication;

import java.io.Serializable;

public class DoiTuong implements Serializable {
    private int hinh;


    public String getChitietND() {
        return ChitietND;
    }

    public void setChitietND(String chitietND) {
        ChitietND = chitietND;
    }

    private  String ChitietND;
    public DoiTuong(int hinh, String tendt, String giadt,String chitietND) {
        this.hinh = hinh;
        this.tendt = tendt;
        this.giadt = giadt;
        this.ChitietND = chitietND;
    }

    private String tendt;

    public int getHinh() {
        return hinh;
    }

    public void setHinh(int hinh) {
        this.hinh = hinh;
    }

    public String getTendt() {
        return tendt;
    }

    public void setTendt(String tendt) {
        this.tendt = tendt;
    }

    public String getGiadt() {
        return giadt;
    }

    public void setGiadt(String giadt) {
        this.giadt = giadt;
    }

    private  String giadt;

}
