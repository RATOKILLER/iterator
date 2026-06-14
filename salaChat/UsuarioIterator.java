import java.util.List;

public class UsuarioIterator implements Iterator {
    private List<Usuario> usuarios;
    private int posicao;

    public UsuarioIterator(List<Usuario> usuarios) {
        this.usuarios = usuarios;
        this.posicao = 0;
    }

    @Override
    public boolean hasNext() {
        if (posicao >= usuarios.size()) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public Usuario next() {
        Usuario u = usuarios.get(posicao);
        posicao++;
        return u;
    }
}