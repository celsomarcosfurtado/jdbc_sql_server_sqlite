package br.dev.celso.gamesdesktop;

import br.dev.celso.gamesdesktop.data.ConexaoSQLite;
import br.dev.celso.gamesdesktop.ui.MainAppGames;
import javafx.application.Application;

import java.sql.Connection;
import java.sql.DriverManager;

public class Launcher {
    public static void main(String[] args) {

        Application.launch(MainAppGames.class, args);
    }
}
