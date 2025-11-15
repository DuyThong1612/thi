/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ADMIN
 */
public class TheLoai {
    private int matl;
    private String tentl;

    public TheLoai(int matl, String tentl) {
        this.matl = matl;
        this.tentl = tentl;
    }
    public int getMatl() {
        return matl;
    }

    public void setMatl(int matl) {
        this.matl = matl;
    }

    public String getTencd() {
        return tentl;
    }

    public void setTentl(String tentl) {
        this.tentl = tentl;
    }

    @Override
    public String toString() {
        return "TheLoai{" + "matl=" + matl + ", tentl=" + tentl + '}';
    }
}
