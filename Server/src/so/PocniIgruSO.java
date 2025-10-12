/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import domen.Igra;
import domen.Korisnik;

/**
 *
 * @author Ognjen
 */
public class PocniIgruSO extends AbstractSO {

    private Korisnik k;
    private String kombinacija;

    public PocniIgruSO(Korisnik k, String kombinacija) throws Exception {
        super();
        this.k = k;
        this.kombinacija = kombinacija;
    }

    @Override
    public void validate(Object obj) throws Exception {
    }

    @Override
    public void executeOperation(Object obj) throws Exception {
        dbbr.kreirajIgru(kombinacija, k);
    }

}
