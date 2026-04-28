public class App {
    
    public static void main(String[] args) {

        Biblioteca fct = new Biblioteca();

        LivroFisico l1 = new LivroFisico("Dom Casmurro", "Jorgim","88888888", 1970, 2 );
        LivroFisico l2 = new LivroFisico("Conceitos de LP", "Robert Sebesta", "9999999999999", 1990, 1);
        LivroFisico l3 = new LivroFisico("Capitaes de areia", "Jorge Amado", "1111111111111", 1946, 5);

        LivroDigital l4 = new LivroDigital("Dom Casmurro", "Jorgim","88888888", 1970, "PDF", 22);
        LivroDigital l5 = new LivroDigital("Conceitos de LP", "Robert Sebesta", "9999999999999", 1990, "PDF", 18);

        Usuario u1 = new Usuario("Amanda");
        Usuario u2 = new Usuario("Jamiro");
        Usuario u3 = new Usuario("Jandiro");

        fct.adicionaLivroFisicoABiblioteca(l3);
        fct.adicionaLivroFisicoABiblioteca(l2);
        fct.adicionaLivroFisicoABiblioteca(l1);
        
        fct.adicionaLivroDigitalABiblioteca(l4);
        fct.adicionaLivroDigitalABiblioteca(l5);

        u1.emprestarLivroF(l1);
        u2.emprestarLivroF(l1);
        u2.emprestarLivroD(l5);
        u2.emprestarLivroD(l4);
        u3.emprestarLivroF(l1);
        u3.emprestarLivroF(l2);
        u2.devolverLivro(l1);
        u3.emprestarLivroF(l1);
        u2.emprestarLivroF(l3);

        u1.quantidadeEmprestada();
        u2.quantidadeEmprestada();
        u3.quantidadeEmprestada();
        
        l1.quantidadeDisponivel();
        l2.quantidadeDisponivel();
        l3.quantidadeDisponivel();
        u3.emprestarLivroF(l3);
        l3.quantidadeDisponivel();
        u3.devolverLivro(l3);
        l3.quantidadeDisponivel();


    }
}
