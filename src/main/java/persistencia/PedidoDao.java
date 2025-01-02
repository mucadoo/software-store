package persistencia;

import entidades.Cliente;
import entidades.Estoque;
import entidades.FormaPagamento;
import entidades.ItemPedido;
import entidades.Pedido;
import entidades.Produto;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PedidoDao implements PedidoDaoInterface {

    private PreparedStatement listarPendentesStatement;
    private PreparedStatement inserirStatement;
    private PreparedStatement inserirItemStatement;
    private PreparedStatement updateFinStatement;
    private PreparedStatement listarFinalStatement;
    private PreparedStatement buscarStatement;
    private PreparedStatement buscarItens;
    private PreparedStatement updateStatement;
    private PreparedStatement delItems;
    private PreparedStatement updateEstoque;

    public PedidoDao(ConexaoInterface conexao)  {
        try {
            String sql;
            sql = "insert into pedido (id_cliente) values (?)";
            inserirStatement = conexao.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            sql = "update pedido set id_cliente = ? where id_pedido = ?";
            updateStatement = conexao.getConnection().prepareStatement(sql);
            sql = "delete from item_pedido where id_pedido = ?";
            delItems = conexao.getConnection().prepareStatement(sql);
            sql = "insert into item_pedido values (?,?,?)";
            inserirItemStatement = conexao.getConnection().prepareStatement(sql);
            sql = "select a.id_pedido, data_realizado, data_retirado, a.id_cliente, b.nome, telefone, email, cpf_cnpj, SUM(quantidade * preco) as total from pedido a join cliente b on a.id_cliente = b.id_cliente join item_pedido c on a.id_pedido = c.id_pedido join produto d on c.id_produto = d.id_produto where data_retirado is null group by a.id_pedido, data_realizado, data_retirado, a.id_cliente, b.nome, telefone, email, cpf_cnpj";
            listarPendentesStatement = conexao.getConnection().prepareStatement(sql);
            sql = "select a.id_pedido, data_realizado, data_retirado, a.id_cliente, b.nome, telefone, email, cpf_cnpj, SUM(quantidade * preco) as total from pedido a join cliente b on a.id_cliente = b.id_cliente join item_pedido c on a.id_pedido = c.id_pedido join produto d on c.id_produto = d.id_produto where data_retirado is not null group by a.id_pedido, data_realizado, data_retirado, a.id_cliente, b.nome, telefone, email, cpf_cnpj";
            listarFinalStatement = conexao.getConnection().prepareStatement(sql);
            sql = "select a.id_pedido, data_realizado, data_retirado, a.id_cliente, b.nome, telefone, email, cpf_cnpj, SUM(quantidade * preco) as total from pedido a join cliente b on a.id_cliente = b.id_cliente join item_pedido c on a.id_pedido = c.id_pedido join produto d on c.id_produto = d.id_produto where a.id_pedido = ? group by a.id_pedido, data_realizado, data_retirado, a.id_cliente, b.nome, telefone, email, cpf_cnpj";
            buscarStatement = conexao.getConnection().prepareStatement(sql);
            sql = "select a.id_produto, b.nome, a.quantidade, b.preco from item_pedido a join produto b on a.id_produto = b.id_produto where a.id_pedido = ?";
            buscarItens = conexao.getConnection().prepareStatement(sql);
            sql = "update pedido set id_forma_pagamento = ?, data_retirado = current_timestamp where id_pedido = ?";
            updateFinStatement = conexao.getConnection().prepareStatement(sql);
            sql = "update estoque set quantidade = quantidade - (select quantidade from item_pedido where id_produto = estoque.id_produto and id_pedido = ?) where id_produto in(select id_produto from item_pedido where id_pedido = ?)";
            updateEstoque = conexao.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(PedidoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void inserir(Pedido p)  {
        try {
            inserirStatement.setLong(1, p.getCliente().getIdCliente());
            inserirStatement.executeUpdate();
            ResultSet rs = inserirStatement.getGeneratedKeys();
            rs.next();
            long idPedido = rs.getLong(1);
            for (ItemPedido i : p.getItems()) {
                inserirItemStatement.setLong(1, idPedido);
                inserirItemStatement.setLong(2, i.getProduto().getIdProduto());
                inserirItemStatement.setInt(3, i.getQuantidade());
                inserirItemStatement.executeUpdate();
            }
        } catch (SQLException ex) {
            Logger.getLogger(PedidoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Pedido> listarPendentes()  {
        List<Pedido> pedidos = new ArrayList<>();
        try {
            ResultSet result = listarPendentesStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("id_pedido");
                Date dtRealizado = result.getTimestamp("data_realizado");
                Date dtRetirado = result.getTimestamp("data_retirado");
                Double total = result.getDouble("total");
                Cliente cli = new Cliente(result.getLong("id_cliente"), result.getString("nome"), result.getString("telefone"), result.getString("email"), result.getString("cpf_cnpj"));
                Pedido p = new Pedido(id, null, dtRealizado, dtRetirado, cli, null, total, null);
                pedidos.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return pedidos;
    }

    @Override
    public void updateFin(Pedido p)  {
        try {
            updateFinStatement.setLong(1, p.getPagamento().getIdForma());
            updateFinStatement.setLong(2, p.getIdPedido());
            updateFinStatement.executeUpdate();
            updateEstoque.setLong(1, p.getIdPedido());
            updateEstoque.setLong(2, p.getIdPedido());
            updateEstoque.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(PedidoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Pedido> listarFinalizados()  {
        List<Pedido> pedidos = new ArrayList<>();
        try {
            ResultSet result = listarFinalStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("id_pedido");
                Date dtRealizado = result.getTimestamp("data_realizado");
                Date dtRetirado = result.getTimestamp("data_retirado");
                Double total = result.getDouble("total");
                Cliente cli = new Cliente(result.getLong("id_cliente"), result.getString("nome"), result.getString("telefone"), result.getString("email"), result.getString("cpf_cnpj"));
                Pedido p = new Pedido(id, null, dtRealizado, dtRetirado, cli, null, total, null);
                pedidos.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return pedidos;
    }

    @Override
    public Pedido buscar(Long id) {
        List<ItemPedido> items = new ArrayList<>();
        Pedido p = null;
        try {
            buscarStatement.setLong(1, id);
            ResultSet result = buscarStatement.executeQuery();
            result.next();
            Date dtRealizado = result.getTimestamp("data_realizado");
            Date dtRetirado = result.getTimestamp("data_retirado");
            Double total = result.getDouble("total");
            Cliente cli = new Cliente(result.getLong("id_cliente"), result.getString("nome"), result.getString("telefone"), result.getString("email"), result.getString("cpf_cnpj"));
            buscarItens.setLong(1, id);
            result = buscarItens.executeQuery();
            while (result.next()) {
                Long idProd = result.getLong("id_produto");
                String nome = result.getString("nome");
                Integer qtde = result.getInt("quantidade");
                BigDecimal preco = result.getBigDecimal("preco");
                ItemPedido i = new ItemPedido(qtde, new Produto(idProd, nome, null, preco, new Estoque(null, null)));
                items.add(i);
            }
            p = new Pedido(id, items, dtRealizado, dtRetirado, cli, new FormaPagamento(null, null), total, null);
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return p;
    }
    
    @Override
    public void update(Pedido p)  {
        try {
            updateStatement.setLong(1, p.getCliente().getIdCliente());
            updateStatement.setLong(2, p.getIdPedido());
            updateStatement.executeUpdate();
            delItems.setLong(1, p.getIdPedido());
            delItems.executeUpdate();
            for (ItemPedido i : p.getItems()) {
                inserirItemStatement.setLong(1, p.getIdPedido());
                inserirItemStatement.setLong(2, i.getProduto().getIdProduto());
                inserirItemStatement.setInt(3, i.getQuantidade());
                inserirItemStatement.executeUpdate();
            }
        } catch (SQLException ex) {
            Logger.getLogger(PedidoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


}