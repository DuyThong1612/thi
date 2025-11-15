/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

/**
 *
 * @author ADMIN
 */
public class SanPham {
    private int masanpham;
    private String tensanpham;
    private int dongia;
    private int masp;
    private int manxb;
    private String hinh;
    private Date ngaycapnhat;

    public SanPham() {
    }

    public SanPham(int masanpham, String tensanpham, int dongia, int masp, int manxb, String hinh, Date ngaycapnhat) {
        this.masanpham = masanpham;
        this.tensanpham = tensanpham;
        this.dongia = dongia;
        this.masp = masp;
        this.manxb = manxb;
        this.hinh = hinh;
        this.ngaycapnhat = ngaycapnhat;
    }

    public int getMasanpham() {
        return masanpham;
    }

    public void setMasanpham(int masanpham) {
        this.masanpham = masanpham;
    }

    public String getTensanpham() {
        return tensanpham;
    }

    public void setTensanpham(String tensanpham) {
        this.tensanpham = tensanpham;
    }

    public int getDongia() {
        return dongia;
    }

    public void setDongia(int dongia) {
        this.dongia = dongia;
    }

    public int getMasp() {
        return masp;
    }

    public void setMasp(int masp) {
        this.masp = masp;
    }

    public int getManxb() {
        return manxb;
    }

    public void setManxb(int manxb) {
        this.manxb = manxb;
    }

    public String getHinh() {
        return hinh;
    }

    public void setHinh(String hinh) {
        this.hinh = hinh;
    }

    public Date getNgaycapnhat() {
        return ngaycapnhat;
    }

    public void setNgaycapnhat(Date ngaycapnhat) {
        this.ngaycapnhat = ngaycapnhat;
    }

    @Override
    public String toString() {
        return "SanPham{" + "masanpham=" + masanpham + ", tensanpham=" + tensanpham + ", dongia=" + dongia + ", masp=" + masp + ", manxb=" + manxb + ", hinh=" + hinh + ", ngaycapnhat=" + ngaycapnhat + '}';
    }
}
