/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import domen.Igra;
import domen.Kombinacija;
import domen.Korisnik;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.stream.Collectors;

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

    public void kreirajIgru(String kombinacija, Korisnik korisnik) throws Exception {
        try {
            String query = "INSERT INTO igra (datum,kombinacija,brojPokusaja,rezultat,idKorisnika) VALUES (?,?,?,?,?)";
            PreparedStatement ps = DatabaseConnection.getInstance().getConnection().prepareStatement(query);
            ps.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            ps.setString(2, kombinacija);
            ps.setInt(3, 0);
            ps.setBoolean(4, false);
            ps.setInt(5, korisnik.getId());
            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("A new message was inserted successfully!");
            }

        } catch (Exception e) {
            System.out.println("Neuspesno dodavanje objekta u bazu!\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public void sacuvajKombinaciju(Kombinacija kombinacija, int idIgre) throws Exception {
        try {
            String query = "INSERT INTO kombinacija (rb,zadataKomb,pogodjeniNaMestu,pogodjeniNeNaMestu,idIgre) VALUES (?,?,?,?,?)";
            PreparedStatement ps = DatabaseConnection.getInstance().getConnection().prepareStatement(query);
            ps.setInt(1, kombinacija.getRb());
            ps.setString(2, kombinacija.getBroj1() + "-" + kombinacija.getBroj2() + "-" + kombinacija.getBroj3() + "-" + kombinacija.getBroj4());
            ps.setInt(3, kombinacija.getPogodjeni());
            ps.setInt(4, kombinacija.getNisuPogodjeni());
            ps.setInt(5, idIgre);
            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("A new message was inserted successfully!");
            }
            ps.close();

        } catch (Exception e) {
            System.out.println("Neuspesno dodavanje objekta u bazu!\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public void sacuvajIgru(Igra igra) throws Exception {
        int gameId;
        try {
            String query = "INSERT INTO igra (datum,kombinacija,brojPokusaja,rezultat,idKorisnika) VALUES (?,?,?,?,?)";
            PreparedStatement ps = DatabaseConnection.getInstance().getConnection().prepareStatement(query);
            ps.setTimestamp(1, igra.getDatum());
            ps.setString(2, Arrays.stream(igra.getKombinacija())
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining("-")));
            ps.setInt(3, igra.getBrojPokusaja());
            ps.setBoolean(4, igra.isRezultat());
            ps.setInt(5, igra.getKorisnik().getId());
            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("A new message was inserted successfully!");
            }
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new SQLException("No generated key returned");
                }
                gameId = rs.getInt(1);   // ← your new igra.id
                igra.setId(gameId);
            }

            if (igra.getPokusaji() != null) {
                for (Kombinacija k : igra.getPokusaji()) {
                    sacuvajKombinaciju(k, gameId);
                }
            }

            ps.close();
            DatabaseConnection.getInstance().getConnection().commit();
        } catch (Exception e) {
            System.out.println("Neuspesno dodavanje objekta u bazu!\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

}
