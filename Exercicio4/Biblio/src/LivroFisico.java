public class LivroFisico extends Livro{

    protected  String titulo;
    protected  String autor;
    protected  String ISBN;
    protected  int ano;
    protected  int quantidade;
    protected boolean disponivel;


    public LivroFisico(String titulo, String autor, String iSBN, int ano, int quantidade) {
        
        super(titulo, autor, iSBN, quantidade);
        this.quantidade = quantidade;
        this.disponivel=true;
    }



    public void quantidadeDisponivel() {

        System.out.println("Quantidade de livros "+this.getTitulo()+ " disponiveis: "+ this.getQuantidade());
    }


    public void livroEmprestado() {

        this.quantidade-=1;

        if(this.quantidade<1) {

            this.disponivel=false;
        }
    }

    public void livroDevolvido() {

        this.quantidade+=1;

        if(!this.disponivel) {

            this.disponivel=true;
        }
    }




    public int getQuantidade() {
        return quantidade;
    }


    public boolean isDisponivel() {
        return disponivel;
    }
   
    
}