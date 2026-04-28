public class Livro {
    
    protected  String titulo;
    protected  String autor;
    protected  String ISBN;
    protected  int ano;

    public Livro(String titulo, String autor, String iSBN, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ISBN = iSBN;
        this.ano = ano;
    }

        public String getTitulo() {
        return titulo;
    }


    public String getAutor() {
        return autor;
    }


    public String getISBN() {
        return ISBN;
    }


    public int getAno() {
        return ano;
    }
    
}
