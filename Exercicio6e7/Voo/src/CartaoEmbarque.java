public class CartaoEmbarque {
    
    private Usuario usuario;
    private int numeroPoltrona; 
    private String classe;
    private String nomeVoo;

    public CartaoEmbarque(String classe, int numeroPoltrona, Usuario usuario, String nomeVoo) {
        this.classe = classe;
        this.nomeVoo=nomeVoo;
        this.numeroPoltrona = numeroPoltrona;
        this.usuario = usuario;
    }

    

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public int getNumeroPoltrona() {
        return numeroPoltrona;
    }
    
    public void setNumeroPoltrona(int numeroPoltrona) {
        this.numeroPoltrona = numeroPoltrona;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

}
