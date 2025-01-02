package persistencia;

import entidades.Cliente;
import java.util.List;

public interface ClienteDaoInterface {

    List<Cliente> listar();

    void inserir(Cliente c);

    public Cliente buscar(long id);

    public void update(Cliente c);

    public void delete(long id);
}
