package entidades;

public class Cliente {

    private Long idCliente;
    private String nome;
    private String telefone;
    private String email;
    private String cpf_cnpj;

    public Cliente(Long idCliente, String nome, String telefone, String email, String cpf_cnpj) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.cpf_cnpj = cpf_cnpj;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf_cnpj() {
        return cpf_cnpj;
    }

    public void setCpf_cnpj(String cpf_cnpj) {
        this.cpf_cnpj = cpf_cnpj;
    }

    public String toJson() {
        return "{"
                + "\"id\": \"" + this.idCliente + "\","
                + "\"nome\": \"" + this.nome + "\","
                + "\"tel\": \"" + this.telefone + "\","
                + "\"email\": \"" + this.email + "\","
                + "\"cpf_cnpj\": \"" + this.cpf_cnpj + "\""
                + "}";
    }

}
