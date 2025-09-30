/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Korisnik;
import so.LoginSO;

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

}
