package br.dev.celso.gamesdesktop.data;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoSQLite {

    public static Connection getConnection(){
        String url = "jdbc:sqlite:C:/Users/Celso/Documents/SENAC/SQLite/sqlite-tools-win-x64-3530000/aula.db";

        try {
            Connection conn = DriverManager.getConnection(url);
            System.out.println("Conectado com sucesso ao SQLITE!");
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
