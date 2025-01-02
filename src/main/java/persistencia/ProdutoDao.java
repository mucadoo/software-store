package persistencia;

import entidades.Estoque;
import entidades.Produto;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProdutoDao implements ProdutoDaoInterface {

    private ConexaoInterface conexao;
    private PreparedStatement listarStatement;
    private PreparedStatement inserirStatement;
    private PreparedStatement buscarStatement;
    private PreparedStatement updateStatement;
    private PreparedStatement deleteStatement;
    private PreparedStatement inserirEstoqueStatement;
    private PreparedStatement updateEstoqueStatement;
    private PreparedStatement deleteEstoqueStatement;

    public ProdutoDao(ConexaoInterface conexao)  {
        try {
            this.conexao = conexao;
            String sql;
            sql = "select a.id_produto, nome, descricao, preco, b.quantidade, b.quantidade - CASE WHEN (select sum(quantidade) from item_pedido c join pedido d on c.id_pedido = d.id_pedido where d.ativo = true and d.data_retirado is null and c.id_produto = a.id_produto group by c.id_produto) is null THEN 0 ELSE (select sum(quantidade) from item_pedido c join pedido d on c.id_pedido = d.id_pedido where d.ativo = true and d.data_retirado is null and c.id_produto = a.id_produto group by c.id_produto) END as qtde_disp from produto a join estoque b on a.id_produto = b.id_produto";
            listarStatement = conexao.getConnection().prepareStatement(sql);
            sql = "select a.id_produto, nome, descricao, preco, quantidade from produto a join estoque b on a.id_produto = b.id_produto where a.id_produto=?";
            buscarStatement = conexao.getConnection().prepareStatement(sql);
            sql = "insert into produto (nome, descricao, preco) values (?,?,?)";
            inserirStatement = conexao.getConnection().prepareStatement(sql);
            sql = "insert into estoque (id_produto, quantidade) values ((select max(id_produto) from produto),?)";
            inserirEstoqueStatement = conexao.getConnection().prepareStatement(sql);
            sql = "update produto set nome=?, descricao=?, preco=? where id_produto=?";
            updateStatement = conexao.getConnection().prepareStatement(sql);
            sql = "update estoque set quantidade=? where id_produto=?";
            updateEstoqueStatement = conexao.getConnection().prepareStatement(sql);
            sql = "delete from produto where id_produto=?";
            deleteStatement = conexao.getConnection().prepareStatement(sql);
            sql = "delete from estoque where id_produto=?";
            deleteEstoqueStatement = conexao.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(ProdutoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Produto> listar()  {
        List<Produto> produtos = new ArrayList<>();
        try {
            ResultSet result = listarStatement.executeQuery();
            while (result.next()) {
                Long id = result.getLong("id_produto");
                String nome = result.getString("nome");
                String desc = result.getString("descricao");
                BigDecimal preco = result.getBigDecimal("preco");
                Integer qtde = result.getInt("quantidade");
                Integer qtdeDisp = result.getInt("qtde_disp");
                Produto p = new Produto(id, nome, desc, preco, new Estoque(qtde, qtdeDisp));
                produtos.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return produtos;
    }

    @Override
    public void inserir(Produto p)  {
        try {
            inserirStatement.setString(1, p.getNome());
            inserirStatement.setString(2, p.getDescricao());
            inserirStatement.setBigDecimal(3, p.getPreco());
            inserirStatement.executeUpdate();
            inserirEstoqueStatement.setInt(1, p.getEstoque().getQtde());
            inserirEstoqueStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ProdutoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public Produto buscar(long id)  {
        Produto p = null;
        try {
            buscarStatement.setLong(1, id);
            ResultSet result = buscarStatement.executeQuery();
            while (result.next()) {
                String nome = result.getString("nome");
                String desc = result.getString("descricao");
                BigDecimal preco = result.getBigDecimal("preco");
                Integer qtde = result.getInt("quantidade");
                p = new Produto(id, nome, desc, preco, new Estoque(qtde, null));
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return p;
    }

    @Override
    public void update(Produto p)  {
        try {
            updateStatement.setString(1, p.getNome());
            updateStatement.setString(2, p.getDescricao());
            updateStatement.setBigDecimal(3, p.getPreco());
            updateStatement.setLong(4, p.getIdProduto());
            updateStatement.executeUpdate();
            updateEstoqueStatement.setInt(1, p.getEstoque().getQtde());
            updateEstoqueStatement.setLong(2, p.getIdProduto());
            updateEstoqueStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ProdutoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void delete(long id)  {
        try {
            deleteEstoqueStatement.setLong(1, id);
            deleteEstoqueStatement.executeUpdate();
            deleteStatement.setLong(1, id);
            deleteStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ProdutoDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
