import java.util.ArrayList;

public class Biblioteca {
    

    private ArrayList<LivroFisico> livrosf;
    private ArrayList<LivroDigital> livrosd;


    public Biblioteca() {

        this.livrosf = new ArrayList<LivroFisico>();
        this.livrosd = new ArrayList<LivroDigital>();
    }


    public ArrayList<LivroFisico> getLivrosf() {
        return livrosf;
    }

    public void setLivrosf(ArrayList<LivroFisico> livrosf) {
        this.livrosf = livrosf;
    }
    
    public ArrayList<LivroDigital> getLivrosd() {
        return livrosd;
    }

    public void setLivrosd(ArrayList<LivroDigital> livrosd) {
        this.livrosd = livrosd;
    }

    public void adicionaLivroFisicoABiblioteca(LivroFisico livro) {

        this.livrosf.add(livro);
    }

    public void adicionaLivroDigitalABiblioteca(LivroDigital livro) {

        this.livrosd.add(livro);
    }

    
}
