package com.egzamin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {

    private JTextField poleImie = new JTextField(10);
    private JTextField poleNazwisko = new JTextField(10);
    private JTextField poleStanowisko = new JTextField(10);
    private JButton przyciskDodaj = new JButton("Dodaj Pracownika");

    private DefaultTableModel modelTabeli;
    private JTable tabela;

    public MainFrame() {
        setTitle("INF.04 - System Obsługi Pracowników");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelFormularza = new JPanel();
        panelFormularza.add(new JLabel("Imię:"));
        panelFormularza.add(poleImie);
        panelFormularza.add(new JLabel("Nazwisko:"));
        panelFormularza.add(poleNazwisko);
        panelFormularza.add(new JLabel("Stanowisko:"));
        panelFormularza.add(poleStanowisko);
        panelFormularza.add(przyciskDodaj);
        add(panelFormularza, BorderLayout.NORTH);

        String[] kolumny = {"ID", "Imię", "Nazwisko", "Stanowisko"};
        modelTabeli = new DefaultTableModel(kolumny, 0);
        tabela = new JTable(modelTabeli);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }


    public String getImie() {
        return poleImie.getText();
    }

    public String getNazwisko() {
        return poleNazwisko.getText();
    }

    public String getStanowisko() {
        return poleStanowisko.getText();
    }

    public void czyscPola() {
        poleImie.setText("");
        poleNazwisko.setText("");
        poleStanowisko.setText("");
    }

    public void czyscTabele() {
        modelTabeli.setRowCount(0);
    }

    public void dodajWiersz(int id, String imie, String nazwisko, String stanowisko) {
        modelTabeli.addRow(new Object[]{id, imie, nazwisko, stanowisko});
    }

    public void dodajListenerPrzycisku(ActionListener listener) {
        przyciskDodaj.addActionListener(listener);
    }

    public void pokazInfo(String tekst) {
        JOptionPane.showMessageDialog(this, tekst);
    }

    public void pokazOstrzezenie(String tekst) {
        JOptionPane.showMessageDialog(this, tekst, "Błąd walidacji", JOptionPane.WARNING_MESSAGE);
    }

    public void pokazBlad(String tekst) {
        JOptionPane.showMessageDialog(this, tekst, "Błąd", JOptionPane.ERROR_MESSAGE);
    }
}
