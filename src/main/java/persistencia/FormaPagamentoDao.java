package persistencia;

import entidades.FormaPagamento;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FormaPagamentoDao implements FormaPagtoDaoInterface {

    private ConexaoInterface conexao;
    private PreparedStatement listarStatement;

    public FormaPagamentoDao(ConexaoInterface conexao)  {
        try {
            this.conexao = conexao;
            String sql;
            sql = "select * from forma_pagamento";
            listarStatement = conexao.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(FormaPagamentoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<FormaPagamento> listar()  {
        List<FormaPagamento> pagtos = new ArrayList<>();
        try {
            ResultSet result = listarStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("id_forma_pagamento");
                String nome = result.getString("nome");
                FormaPagamento f = new FormaPagamento(id, nome);
                pagtos.add(f);
            }
        } catch (SQLException ex) {
            Logger.getLogger(FormaPagamentoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return pagtos;
    }

}
