/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

/**
 *
 * @author Ognjen
 */
public class Kombinacija {

    private int rb;

    private int broj1;
    private int broj2;
    private int broj3;
    private int broj4;

    private int pogodjeni;
    private int nisuPogodjeni;

    public Kombinacija() {
    }

    public Kombinacija(int rb, int broj1, int broj2, int broj3, int broj4, int pogodjeni, int nisuPogodjeni) {
        this.rb = rb;
        this.broj1 = broj1;
        this.broj2 = broj2;
        this.broj3 = broj3;
        this.broj4 = broj4;
        this.pogodjeni = pogodjeni;
        this.nisuPogodjeni = nisuPogodjeni;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public int getBroj1() {
        return broj1;
    }

    public void setBroj1(int broj1) {
        this.broj1 = broj1;
    }

    public int getBroj2() {
        return broj2;
    }

    public void setBroj2(int broj2) {
        this.broj2 = broj2;
    }

    public int getBroj3() {
        return broj3;
    }

    public void setBroj3(int broj3) {
        this.broj3 = broj3;
    }

    public int getBroj4() {
        return broj4;
    }

    public void setBroj4(int broj4) {
        this.broj4 = broj4;
    }

    public int getPogodjeni() {
        return pogodjeni;
    }

    public void setPogodjeni(int pogodjeni) {
        this.pogodjeni = pogodjeni;
    }

    public int getNisuPogodjeni() {
        return nisuPogodjeni;
    }

    public void setNisuPogodjeni(int nisuPogodjeni) {
        this.nisuPogodjeni = nisuPogodjeni;
    }

    @Override
    public String toString() {
        return "Kombinacija{" + "rb=" + rb + ", broj1=" + broj1 + ", broj2=" + broj2 + ", broj3=" + broj3 + ", broj4=" + broj4 + ", pogodjeni=" + pogodjeni + ", nisuPogodjeni=" + nisuPogodjeni + '}';
    }

}
