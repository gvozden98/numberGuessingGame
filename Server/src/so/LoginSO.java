/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import domen.Korisnik;

/**
 *
 * @author Ognjen
 */
public class LoginSO extends AbstractSO {

    private Korisnik korisnik;

    public LoginSO() throws Exception {
        super();
    }

    @Override
    public void validate(Object obj) throws Exception {
        if (!(obj instanceof Korisnik) && korisnik.getPassword() != null && korisnik.getUsername() != null) {
            throw new Exception("It is not a korisnik");
        }
    }

    @Override
    public void executeOperation(Object obj) throws Exception {
        korisnik = dbbr.getKorisnik((Korisnik) obj);
        if (korisnik == null) {
            throw new Exception("Korisnik ne postoji.");
        }
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

}
