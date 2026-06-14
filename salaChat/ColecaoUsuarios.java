import java.util.ArrayList;
import java.util.List;

public class ColecaoUsuarios implements Agregado {
    private List<Usuario> usuarios;

    public ColecaoUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public void adicionarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    @Override
    public Iterator criarIterator() {
        return new UsuarioIterator(this.usuarios);
    }
}