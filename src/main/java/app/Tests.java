package app;

import entidades.Estoque;
import entidades.Produto;
import java.math.BigDecimal;
import persistencia.Conexao;
import persistencia.ProdutoDao;

public class Tests {

    private static final Conexao CONEXAO = new Conexao("localhost", 1527, "SW_STORE", "adm", "adm");

    public static void main(String[] args) {
        inserirProduto();
    }

    public static void inserirProduto() {
        Produto p = new Produto(null, "Samucão", "Meu deuzício", new BigDecimal("50"), new Estoque(5, null));
        ProdutoDao pDao = new ProdutoDao(CONEXAO);
        pDao.inserir(p);
        for (Produto prod : pDao.listar()) {
            System.out.println(prod.toJson());
        }
    }
}
