/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import domen.Korisnik;
import java.sql.*;

/**
 *
 * @author Ognjen
 */
public class DatabaseBroker {

    public Korisnik getKorisnik(Korisnik korisnik) throws Exception {
        try {
            String query = "SELECT * FROM korisnik WHERE username = ? AND password=?";
            PreparedStatement ps = DatabaseConnection.getInstance().getConnection().prepareStatement(query);
            ps.setString(1, korisnik.getUsername());
            ps.setString(2, korisnik.getPassword());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                korisnik.setId(rs.getInt("id"));
            } else {
                korisnik = null;
            }
            System.out.println("korisnik uspesno ucitan");
            rs.close();
            ps.close();
        } catch (Exception e) {
            System.out.println("Korisnik nije lepo ucitan iz baze!");
            e.printStackTrace();
            throw e;
        }
        return korisnik;
    }
}
