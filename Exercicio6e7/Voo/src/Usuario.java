public class Usuario {

    private String nomeUsuario;
    private String rg;
    private boolean aceita;
    private CartaoEmbarque cartao;

    
    public Usuario(String nomeUsuario, String rg,boolean aceita) {
        
        this.aceita=aceita;
        this.nomeUsuario = nomeUsuario;
        this.rg = rg;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }
    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }
    public String getRg() {
        return rg;
    }
    public void setRg(String rg) {
        this.rg = rg;
    }

    public boolean isAceita() {
        return aceita;
    }

    public void setAceita(boolean aceita) {
        this.aceita = aceita;
    }

    public CartaoEmbarque getCartao() {
        return cartao;
    }

    public void setCartao(CartaoEmbarque cartao) {
        this.cartao = cartao;
    }


    
}
