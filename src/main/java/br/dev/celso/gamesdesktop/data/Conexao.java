package br.dev.celso.gamesdesktop.data;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection getConnection(){
        String url = "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=games_db;integratedSecurity=true;encrypt=true;trustServerCertificate=true;";

        try {
            Connection conn = DriverManager.getConnection(url);
            System.out.println("Conectado com sucesso!");
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
