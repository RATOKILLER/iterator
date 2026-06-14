public class Main {
    public static void main(String[] args) {
        ColecaoUsuarios grupo = new ColecaoUsuarios();

        grupo.adicionarUsuario(new Usuario("João"));
        grupo.adicionarUsuario(new Usuario("Maria"));
        grupo.adicionarUsuario(new Usuario("Pedro"));
        grupo.adicionarUsuario(new Usuario("Jose"));

        Iterator iterador = grupo.criarIterator();

        System.out.println("--- Lista de Usuarios Online ---");
        
        while (iterador.hasNext()) {
            Usuario u = iterador.next();
            System.out.println("Participante: " + u.getNome());
        }
    }
}