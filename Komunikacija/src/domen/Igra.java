/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author Ognjen
 */
public class Igra {

    private int id;
    private Timestamp datum;
    private int[] kombinacija;
    private int brojPokusaja;
    private List<Kombinacija> pokusaji = new LinkedList<>();
    private boolean rezultat;
    private Korisnik korisnik;

    public Igra() {

    }

    public Igra(Timestamp datum, int[] kombinacija, int brojPokusaja, boolean rezultat, Korisnik korisnik) {
        this.datum = datum;
        this.kombinacija = kombinacija;
        this.brojPokusaja = brojPokusaja;
        this.rezultat = rezultat;
        this.korisnik = korisnik;
    }

    public Igra(int id, Timestamp datum, int[] kombinacija, int brojPokusaja, boolean rezultat, int idKorisnika) {
        this.id = id;
        this.datum = datum;
        this.kombinacija = kombinacija;
        this.brojPokusaja = brojPokusaja;
        this.rezultat = rezultat;
        this.korisnik = korisnik;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Timestamp getDatum() {
        return datum;
    }

    public void setDatum(Timestamp datum) {
        this.datum = datum;
    }

    public int[] getKombinacija() {
        return kombinacija;
    }

    public void setKombinacija(int[] kombinacija) {
        this.kombinacija = kombinacija;
    }

    public int getBrojPokusaja() {
        return brojPokusaja;
    }

    public void setBrojPokusaja(int brojPokusaja) {
        this.brojPokusaja = brojPokusaja;
    }

    public boolean isRezultat() {
        return rezultat;
    }

    public void setRezultat(boolean rezultat) {
        this.rezultat = rezultat;
    }

    public List<Kombinacija> getPokusaji() {
        return pokusaji;
    }

    public void setPokusaji(List<Kombinacija> pokusaji) {
        this.pokusaji = pokusaji;
    }

    @Override
    public String toString() {
        return "Igra{" + "id=" + id + ", datum=" + datum + ", kombinacija=" + kombinacija + ", brojPokusaja=" + brojPokusaja + ", rezultat=" + rezultat + ", idKorisnika=" + korisnik.toString() + '}';
    }

}
