package com.egzamin;

import com.egzamin.controller.AppController;
import com.egzamin.model.DatabaseManager;
import com.egzamin.view.MainFrame;

public class Main {
    public static void main(String[] args) {
        DatabaseManager model = new DatabaseManager();
        MainFrame widok = new MainFrame();
        new AppController(widok, model);

        widok.setVisible(true);
    }
}
