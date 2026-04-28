public class SistemaReserva {
    
    public void cadastraUsuario(Cadastro cadastro, Usuario usuario) {

        if(!cadastro.getCadastrados().contains(usuario)) {

            cadastro.adicionarCadastrado(usuario);
            System.out.println("Usuário "+usuario.getNomeUsuario()+" foi cadastrado!");

        } else {

            System.out.println("Usuário já cadastrado!");
        }

    }

    public void reservaLugar(Voo voo, Usuario usuario, Relatorio relatorio, String classe, Cadastro cadastro) {

        Reserva reserva = new Reserva();

        int reservou = reserva.reservaNoVoo(voo, usuario, classe, cadastro);

        if(reservou>0){

            relatorio.acrescentaNumeroDeReservas();

            if(reservou<6) {

                relatorio.decrementaPrimeiraClasse();
            } else {

                relatorio.decrementaEconomicaClasse();
            }
        }
    }

    public void trocaPosicao(Voo voo, Usuario usuario, int assento) {

        Reserva reserva = new Reserva();
        reserva.mudancaDeAssento(usuario, voo, assento);
    }

    public void trocaClasse(Voo voo, Usuario usuario) {

        Reserva reserva = new Reserva();

        reserva.mudaDeClasse(usuario, voo);

    }

    public void removeDoVoo(Voo voo, Usuario usuario, Relatorio relatorio) {

        Reserva reserva = new Reserva();

        int assento = reserva.liberarAssento(usuario, voo);
        relatorio.decrementaNumeroDeReservas();

        if(assento<6) {

            relatorio.acrescentaPrimeiraClasse();
        } else {

            relatorio.acrescentaEconomicaClasse();
        }
    }

    public void relataTudo(Relatorio relatorio, Voo voo) {

        relatorio.listaPassageiros(voo);

        relatorio.printaNumeroDeReservas();

        relatorio.printaAssentosDisponiveis();
    }
}
