import java.util.ArrayList;

public class Cadastro {

    private ArrayList<Usuario> cadastrados;

    public Cadastro() {
        
        this.cadastrados = new ArrayList<Usuario>();
    }

    public void adicionarCadastrado(Usuario novo) {

        this.cadastrados.add(novo);
    }

    public ArrayList<Usuario> getCadastrados() {
        return cadastrados;
    }

    public void mostrarCadastrados() {

        System.out.println("Lista de usuários cadastrados: \n");
        for(Usuario usuario: this.cadastrados) {

            System.out.println(usuario.getNomeUsuario());
            System.out.println(usuario.getRg());
            System.out.println();
        }
    }
    
}
