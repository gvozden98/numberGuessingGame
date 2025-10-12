/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Igra;
import domen.Korisnik;
import so.LoginSO;
import so.PocniIgruSO;
import so.SacuvajIgruSO;

/**
 *
 * @author Ognjen
 */
public class Controller {

    public Controller() {
    }

    public Korisnik login(Korisnik korisnik) throws Exception {
        LoginSO login = new LoginSO();
        login.executeOperation(korisnik);
        return login.getKorisnik();
    }

    public void kreirajIgru(String kombinacija, Korisnik korisnik) throws Exception {
        PocniIgruSO pocniIgru = new PocniIgruSO(korisnik, kombinacija);
        pocniIgru.executeOperation(korisnik);
    }

    public static void sacuvajIgru(Igra igra) throws Exception {
        SacuvajIgruSO sacuvajIgru = new SacuvajIgruSO();
        sacuvajIgru.execute(igra);
    }

}
