public class Relatorio {
    
    private int numeroDeReservas;
    //listagem de passageiros do voo
    private int assentosDisponiveisPrimeiraClasse;
    private int assentosDisponiveisEconomicaClasse;

    public Relatorio() {

        this.numeroDeReservas=0;
        this.assentosDisponiveisEconomicaClasse=5;
        this.assentosDisponiveisPrimeiraClasse=5;
    }

    public void listaPassageiros(Voo voo) {

        Usuario[] usuarios = new Usuario[11];
        usuarios=voo.getUsuarios();

        System.out.println("Lista de usuários contidos no voo "+ voo.getCodigoVoo() +": ");

        for(Usuario usuario: usuarios) {

            if(usuario!=null) {
                System.out.println(usuario.getNomeUsuario());
            }
            
        }
        System.out.println();

    }

    public void acrescentaNumeroDeReservas() {

        this.numeroDeReservas+=1;
    }

    public void decrementaNumeroDeReservas() {

        this.numeroDeReservas-=1;
    }

    public void acrescentaPrimeiraClasse() {

        this.assentosDisponiveisPrimeiraClasse+=1;
    }

    public void decrementaPrimeiraClasse() {

        this.assentosDisponiveisPrimeiraClasse-=1;
    }

    public void acrescentaEconomicaClasse() {

        this.assentosDisponiveisEconomicaClasse+=1;
    }

    public void decrementaEconomicaClasse() {

        this.assentosDisponiveisEconomicaClasse-=1;
    }

    public void printaAssentosDisponiveis(){

        System.out.println("Assentos disponiveis para a primeira classe: "+this.getAssentosDisponiveisPrimeiraClasse());
        System.out.println("Assentos disponiveis para a classe econômica: "+this.getAssentosDisponiveisEconomicaClasse());
    }

    public void printaNumeroDeReservas() {

        System.out.println("Numero de reservas do voo: "+ this.getNumeroDeReservas());
    }

    public int getNumeroDeReservas() {
        return numeroDeReservas;
    }


    public int getAssentosDisponiveisPrimeiraClasse() {
        return assentosDisponiveisPrimeiraClasse;
    }

    public int getAssentosDisponiveisEconomicaClasse() {
        return assentosDisponiveisEconomicaClasse;
    }

}
