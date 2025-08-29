package com.CuoiKy.myapplication;

public class SanPham {
    public int getHinh() {
        return hinh;
    }

    public SanPham(int stt,int hinh, String tenSP, String maSP, String giaSP,String chitietSP) {
        this.hinh = hinh;
        this.tenSP = tenSP;
        this.maSP = maSP;
        this.giaSP = giaSP;
        this.chitietSP = chitietSP;
        this.stt = stt;
    }


    public void setHinh(int hinh) {
        this.hinh = hinh;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getGiaSP() {
        return giaSP;
    }

    public void setGiaSP(String giaSP) {
        this.giaSP = giaSP;
    }

    private int hinh;
   private String tenSP;
   private  String maSP;
    private  String giaSP;


    public String getChitietSP() {
        return chitietSP;
    }

    public void setChitietSP(String chitietSP) {
        this.chitietSP = chitietSP;
    }

    private String chitietSP;



    public int getStt() {
        return stt;
    }

    public void setStt(int stt) {
        this.stt = stt;
    }

    private int stt;
}
