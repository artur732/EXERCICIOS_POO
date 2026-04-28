public class LivroDigital extends Livro {

    private String formatoArq;
    private int tamanhoArq;

    public LivroDigital(String titulo, String autor, String iSBN, int ano, String formatoArq, int tamanhoArq) {

        super(titulo, autor, iSBN, ano);

        this.formatoArq=formatoArq;
        this.tamanhoArq=tamanhoArq;
    }


    public String getFormatoArq() {
        return formatoArq;
    }

    public int getTamanhoArq() {
        return tamanhoArq;
    }

}
