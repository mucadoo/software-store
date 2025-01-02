package persistencia;

import entidades.Usuario;

public interface UsuarioDaoInterface {
    public Usuario login(String login, String senha) ;
}
