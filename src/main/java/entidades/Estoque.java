package entidades;

public class Estoque {

    private Integer qtde;
    private Integer qtdeDisp;

    public Estoque(Integer qtde, Integer qtdeDisp) {
        this.qtde = qtde;
        this.qtdeDisp = qtdeDisp;
    }

    public Integer getQtde() {
        return qtde;
    }

    public void setQtde(Integer qtde) {
        this.qtde = qtde;
    }

    public Integer getQtdeDisp() {
        return qtdeDisp;
    }

    public void setQtdeDisp(Integer qtdeDisp) {
        this.qtdeDisp = qtdeDisp;
    }

    String toJson() {
        return "{"
                + "\"qtde\": \"" + this.qtde + "\","
                + "\"qtdeDisp\": \"" + this.qtdeDisp + "\""
                + "}";
    }

}
