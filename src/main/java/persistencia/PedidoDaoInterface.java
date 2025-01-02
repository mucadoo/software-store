package persistencia;

import entidades.Pedido;
import java.util.List;

public interface PedidoDaoInterface {

    List<Pedido> listarPendentes();

    List<Pedido> listarFinalizados();

    void inserir(Pedido p);

    public void update(Pedido p);

    public void updateFin(Pedido p);

    public Pedido buscar(Long id);

}
