package com.egzamin.controller;

import com.egzamin.model.DatabaseManager;
import com.egzamin.model.Pracownik;
import com.egzamin.view.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;

public class AppController {

    private MainFrame widok;
    private DatabaseManager model;

    public AppController(MainFrame widok, DatabaseManager model) {
        this.widok = widok;
        this.model = model;

        widok.dodajListenerPrzycisku(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodajPracownika();
            }
        });

        odswiezTabele();
    }

    public void odswiezTabele() {
        try {
            ArrayList<Pracownik> lista = model.pobierzPracownikow();

            widok.czyscTabele();
            for (Pracownik p : lista) {
                widok.dodajWiersz(p.getId(), p.getImie(), p.getNazwisko(), p.getStanowisko());
            }

        } catch (SQLException ex) {
            widok.pokazBlad("Błąd połączenia z bazą danych: " + ex.getMessage());
        }
    }

    public void dodajPracownika() {
        String imie = widok.getImie();
        String nazwisko = widok.getNazwisko();
        String stanowisko = widok.getStanowisko();

        if (imie.trim().isEmpty() || nazwisko.trim().isEmpty() || stanowisko.trim().isEmpty()) {
            widok.pokazOstrzezenie("Wypełnij wszystkie pola!");
            return;
        }

        try {
            Pracownik nowy = new Pracownik(imie, nazwisko, stanowisko);
            model.dodajPracownika(nowy);

            widok.pokazInfo("Pracownik został dodany!!!!!!!!! \uD83D\uDC0E");
            widok.czyscPola();
            odswiezTabele();

        } catch (SQLException ex) {
            widok.pokazBlad("Błąd zapisu do bazy: " + ex.getMessage());
        }
    }
}
