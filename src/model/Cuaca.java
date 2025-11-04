/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Cuaca {
    private String kota;
    private double suhu;
    private String kondisi;

    public Cuaca(String kota, double suhu, String kondisi) {
        this.kota = kota;
        this.suhu = suhu;
        this.kondisi = kondisi;
    }

    public String getKota() {
        return kota;
    }

    public double getSuhu() {
        return suhu;
    }

    public String getKondisi() {
        return kondisi;
    }

    @Override
    public String toString() {
        return kota + " - " + suhu + "°C - " + kondisi;
    }
}

