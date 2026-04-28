import java.util.ArrayList;

public class Usuario {
    
    private String nome;
    private ArrayList<LivroFisico> emprestimosF;
    private ArrayList<LivroDigital> emprestimosD;

    public Usuario(String nome) {

        this.nome = nome;

        this.emprestimosF = new ArrayList<LivroFisico>();
        this.emprestimosD = new ArrayList<LivroDigital>();

    }

    public void emprestarLivroF(LivroFisico livro) {

        if(livro.isDisponivel()) {

            livro.livroEmprestado();
            this.emprestimosF.add(livro);
            System.out.println("Livro "+ livro.getTitulo()+ " emprestado!");
        } else {

            System.out.println("Livro não está disponível!");
        }
    }

    public void devolverLivro(LivroFisico livro) {

        livro.livroDevolvido();
        this.emprestimosF.remove(livro);
        System.out.println("Livro "+ livro.getTitulo()+ " devolvido!");
    }

    public void quantidadeEmprestada() {

        int qtdd=0;
        int cont=0;
        int guard=0;

        for(LivroFisico livro : this.emprestimosF) {
            qtdd++;
            cont++;
        }

        guard+=qtdd;

        if(qtdd>0) {
            System.out.println("Há "+qtdd+" livros físicos emprestados por este usuário!");
        }
        qtdd=0;

        for(LivroDigital livro : this.emprestimosD) {
            qtdd++;
            cont++;
        }
        
        guard+=qtdd;

        if(qtdd>0) {
            System.out.println("Há "+qtdd+" livros digitais emprestados por este usuário!");
        }

        if(cont==0) {

            System.out.println("Não há emprestimos desse usuário!");
        } else {

            System.out.println("Total: "+ guard);
        }
    }

    public void emprestarLivroD(LivroDigital livro) {

        this.emprestimosD.add(livro);
        System.out.println("Livro "+ livro.getTitulo()+ " emprestado!");
    }

    public void devolverLivroD(LivroDigital livro) {

        if(this.emprestimosD.contains(livro)) {

            this.emprestimosD.remove(livro);
            System.out.println("Livro "+ livro.getTitulo()+ " devolvido!");
        }
    }

}
