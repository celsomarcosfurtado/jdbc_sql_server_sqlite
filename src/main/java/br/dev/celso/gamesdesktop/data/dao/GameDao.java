package br.dev.celso.gamesdesktop.data.dao;

import br.dev.celso.gamesdesktop.data.Conexao;
import br.dev.celso.gamesdesktop.data.ConexaoSQLite;
import br.dev.celso.gamesdesktop.model.Game;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class GameDao {

    private Game game;
    //private Connection con = Conexao.getConnection();
    private Connection con = ConexaoSQLite.getConnection();

    public GameDao(Game game){
        this.game = game;
    }

    public int salvar(){

        try {
            String sql = "INSERT INTO tbl_games " +
                    "(titulo, estudio, plataforma, data_lancamento, valor, is_finalizado)" +
                    "VALUES(?, ?, ?, ?, ?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);

            stm.setString(1, game.getTitulo());
            stm.setString(2, game.getEstudio());
            stm.setString(3, game.getPlataforma());
            stm.setDate(4, converterStringParaDate(game.getDataLancamento()));
            stm.setDouble(5, game.getValor());
            stm.setBoolean(6, game.getFinalizado());
            int resultado = stm.executeUpdate();

            System.out.println(resultado);
            return resultado;

        } catch (SQLException erro){
            System.out.println(erro.getMessage());
            return 0;
        }

    }

    private Date converterStringParaDate(LocalDate dataLancamento){
        // Converter o LocalDate para Sql.Date
        Date date = Date.valueOf(dataLancamento);
        return date;
    }


}
