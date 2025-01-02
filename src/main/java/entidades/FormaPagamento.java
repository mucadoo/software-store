package entidades;

public class FormaPagamento {

    private Long idForma;
    private String nome;

    public FormaPagamento(Long idForma, String nome) {
        this.idForma = idForma;
        this.nome = nome;
    }

    public Long getIdForma() {
        return idForma;
    }

    public void setIdForma(Long idForma) {
        this.idForma = idForma;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String toJson() {
        return "{"
                + "\"idForma\": \"" + this.idForma + "\","
                + "\"nome\": \"" + this.nome + "\""
                + "}";
    }

}
