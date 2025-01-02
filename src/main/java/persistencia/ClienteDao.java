package persistencia;

import entidades.Cliente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClienteDao implements ClienteDaoInterface {

    private ConexaoInterface conexao;
    private PreparedStatement listarStatement;
    private PreparedStatement inserirStatement;
    private PreparedStatement buscarStatement;
    private PreparedStatement updateStatement;
    private PreparedStatement deleteStatement;

    public ClienteDao(ConexaoInterface conexao)  {
        try {
            this.conexao = conexao;
            String sql;
            sql = "select id_cliente, nome, telefone, email, cpf_cnpj from cliente";
            listarStatement = conexao.getConnection().prepareStatement(sql);
            sql = "select nome, telefone, email, cpf_cnpj from cliente where id_cliente=?";
            buscarStatement = conexao.getConnection().prepareStatement(sql);
            sql = "insert into cliente (nome, telefone, email, cpf_cnpj) values (?,?,?,?)";
            inserirStatement = conexao.getConnection().prepareStatement(sql);
            sql = "update cliente set nome=?, telefone=?, email=?, cpf_cnpj=? where id_cliente=?";
            updateStatement = conexao.getConnection().prepareStatement(sql);
            sql = "delete from cliente where id_cliente=?";
            deleteStatement = conexao.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Cliente> listar()  {
        List<Cliente> clientes = new ArrayList<>();
        try {
            ResultSet result = listarStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("id_cliente");
                String nome = result.getString("nome");
                String tel = result.getString("telefone");
                String email = result.getString("email");
                String cpf_cnpj = result.getString("cpf_cnpj");
                Cliente c = new Cliente(id, nome, tel, email, cpf_cnpj);
                clientes.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return clientes;
    }

    @Override
    public void inserir(Cliente c)  {
        try {
            inserirStatement.setString(1, c.getNome());
            inserirStatement.setString(2, c.getTelefone());
            inserirStatement.setString(3, c.getEmail());
            inserirStatement.setString(4, c.getCpf_cnpj());
            inserirStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public Cliente buscar(long id)  {
        Cliente c = null;
        try {
            buscarStatement.setLong(1, id);
            ResultSet result = buscarStatement.executeQuery();
            while (result.next()) {
                String nome = result.getString("nome");
                String tel = result.getString("telefone");
                String email = result.getString("email");
                String cpf_cnpj = result.getString("cpf_cnpj");
                c = new Cliente(id, nome, tel, email, cpf_cnpj);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return c;
    }

    @Override
    public void update(Cliente c)  {
        try {
            updateStatement.setString(1, c.getNome());
            updateStatement.setString(2, c.getTelefone());
            updateStatement.setString(3, c.getEmail());
            updateStatement.setString(4, c.getCpf_cnpj());
            updateStatement.setLong(5, c.getIdCliente());
            updateStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void delete(long id)  {
        try {
            deleteStatement.setLong(1, id);
            deleteStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
