package entidades;

import java.util.Date;
import java.util.List;

public class Pedido {

    private Long idPedido;
    private List<ItemPedido> items;
    private Date dataRealizado;
    private Date dataRetirado;
    private Cliente cliente;
    private FormaPagamento pagamento;
    private Double valTotal;
    private Boolean ativo;

    public Pedido(Long idPedido, List<ItemPedido> items, Date dataRealizado, Date dataRetirado, Cliente cliente, FormaPagamento pagamento, Double valTotal, Boolean ativo) {
        this.idPedido = idPedido;
        this.items = items;
        this.dataRealizado = dataRealizado;
        this.dataRetirado = dataRetirado;
        this.cliente = cliente;
        this.pagamento = pagamento;
        this.valTotal = valTotal;
        this.ativo = ativo;
    }

    public Long getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }

    public List<ItemPedido> getItems() {
        return items;
    }

    public void setItems(List<ItemPedido> items) {
        this.items = items;
    }

    public Date getDataRealizado() {
        return dataRealizado;
    }

    public void setDataRealizado(Date dataRealizado) {
        this.dataRealizado = dataRealizado;
    }

    public Date getDataRetirado() {
        return dataRetirado;
    }

    public void setDataRetirado(Date dataRetirado) {
        this.dataRetirado = dataRetirado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public FormaPagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(FormaPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public Double getValTotal() {
        return valTotal;
    }

    public void setValTotal(Double valTotal) {
        this.valTotal = valTotal;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public String toJson() {
        return "{"
                + "\"idPedido\": \"" + this.idPedido + "\","
                + "\"items\": [" + this.itemsToJson() + "],"
                + "\"dataRealizado\": \"" + this.dataRealizado + "\","
                + "\"dataRetirado\": \"" + this.dataRetirado + "\","
                + "\"cliente\": " + this.cliente.toJson() + " ,"
                + "\"pagamento\": " + this.pagamento.toJson() + " ,"
                + "\"valTotal\": \"" + this.valTotal + "\","
                + "\"ativo\": \"" + this.ativo + "\""
                + "}";
    }

    private String itemsToJson() {
        String json = "";
        for (ItemPedido item : this.items) {
            json += item.toJson() + ",";
        }
        return json.substring(0, json.length() - 1);
    }

}
