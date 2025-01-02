package entidades;

import java.math.BigDecimal;

public class Produto {

    private Long idProduto;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Estoque estoque;

    public Produto(Long idProduto, String nome, String descricao, BigDecimal preco, Estoque estoque) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Estoque getEstoque() {
        return estoque;
    }

    public void setEstoque(Estoque estoque) {
        this.estoque = estoque;
    }

    public String toJson() {
        return "{"
                + "\"id\": \"" + this.idProduto + "\","
                + "\"nome\": \"" + this.nome + "\","
                + "\"desc\": \"" + this.descricao + "\","
                + "\"preco\": \"" + this.preco + "\","
                + "\"estoque\": " + this.estoque.toJson()
                + "}";
    }

}
