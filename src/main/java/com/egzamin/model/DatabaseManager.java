package com.egzamin.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DatabaseManager {

    private String url = "jdbc:mysql://localhost:3306/baza_egzaminacyjna";
    private String user = "root";
    private String password = "";

    public ArrayList<Pracownik> pobierzPracownikow() throws SQLException {
        ArrayList<Pracownik> lista = new ArrayList<>();

        String query = "SELECT id, imie, nazwisko, stanowisko FROM pracownicy";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Pracownik p = new Pracownik(
                        rs.getInt("id"),
                        rs.getString("imie"),
                        rs.getString("nazwisko"),
                        rs.getString("stanowisko"));
                lista.add(p);
            }
        }

        return lista;
    }

    public void dodajPracownika(Pracownik p) throws SQLException {
        String query = "INSERT INTO pracownicy (imie, nazwisko, stanowisko) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, p.getImie());
            stmt.setString(2, p.getNazwisko());
            stmt.setString(3, p.getStanowisko());
            stmt.executeUpdate();
        }
    }
}
