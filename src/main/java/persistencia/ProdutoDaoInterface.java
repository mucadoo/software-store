package persistencia;

import entidades.Produto;
import java.util.List;

public interface ProdutoDaoInterface {

    List<Produto> listar();

    void inserir(Produto p);

    public Produto buscar(long id);

    public void update(Produto p);

    public void delete(long id);
}
