public class Voo{

    private boolean[] assentos;
    private int capacidade;
    private String codigoVoo;
    private Usuario[] usuarios;

    public Voo(String codigoVoo) {
        this.assentos  = new boolean[11];
        this.usuarios = new Usuario[11];
        for(int i=0; i<10;i++) {
            this.assentos[i]=false;
        }
        this.capacidade = 10;
        this.codigoVoo = codigoVoo;
    }

    public int vagasDisponiveis() {

        int numero=0;
        for(int i=1;i<11;i++) {

            if(!this.assentos[i]) {
                numero++;
            }
        }

        return numero;
    }

    public void adicionarUsuario(Usuario usuario,int posicao) {

        this.usuarios[posicao]=usuario;
    }

    public int averiguaAcentoPorClasse(String classe) {

        if("Primeira".equals(classe)) {

            for(int i=1;i<6;i++) {

                if(!this.assentos[i]) {

                    this.assentos[i]=true;
                    return i;
                }
            }
        }

        if("Economica".equals(classe)) {

            for(int i=6;i<11;i++) {

                if(!this.assentos[i]) {

                    this.assentos[i]=true;
                    return i;
                }
            }
        }

        return -1;
    }

    public boolean verificaAssentoNaPosicao(int pos) {

        if(!this.assentos[pos]) {

            //false, não tem ninguem, pode colocar na posição
            return false;
        } else {

            return true;
        }
    }

    public void trocaPosicoes(int original, int futura) {

        this.assentos[original]=false;
        this.assentos[futura]=true;
        this.usuarios[futura]=this.usuarios[original];
        this.usuarios[original]=null;
    }

    public void printaDisponiveis() {

        System.out.println("Disponíveis: ");

        for (int i = 0; i < 10; i++) {
            if(!this.assentos[i]) {
                System.out.print(i+1+" ");
            }
        }
        System.out.println();

    }


    public void removePosicao(int pos) {

        this.usuarios[pos]=null;
        this.assentos[pos]=false;

    }


    public int mostraDisponibilidadeDaOutraClasse(String classe) {

        if("Economica".equals(classe)) {
            
            for(int i=6;i<11;i++) {

                if(!this.assentos[i]) {

                    return i;
                }
            }
        }

        if("Primeira".equals(classe)) {

            for(int i=1;i<6;i++) {

                if(!this.assentos[i]) {

                    return i;
                }
            }
        }

        return -1;
    }

    public boolean[] getAssentos() {
        return assentos;
    }

    public void setAssentos(boolean[] assentos) {
        this.assentos = assentos;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public String getCodigoVoo() {
        return codigoVoo;
    }

    public void setCodigoVoo(String codigoVoo) {
        this.codigoVoo = codigoVoo;
    }

    public Usuario[] getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Usuario[] usuarios) {
        this.usuarios = usuarios;
    }

    

}
