public class Reserva {

    public Reserva() {

    }
    

    public int reservaNoVoo(Voo voo, Usuario usuario, String classe, Cadastro cadastro) {

        int vagasQtdd=voo.vagasDisponiveis();

        if(cadastro.getCadastrados().contains(usuario)) {
        if(vagasQtdd>0) {

            while(true) {

                int posicao=voo.averiguaAcentoPorClasse(classe);
                if(posicao>0) {

                    voo.adicionarUsuario(usuario, posicao);
                    CartaoEmbarque cartao = new CartaoEmbarque(classe, posicao, usuario, voo.getCodigoVoo());
                    usuario.setCartao(cartao);
                    
                    System.out.println("Usuário (a) "+ usuario.getNomeUsuario()+ " reservou vaga!");
                    return posicao;
                } else {

                    System.out.println("Assento ocupado!");
                    //printar que usuário aceirou trocar de classe
                    if(usuario.isAceita()) {

                        if("Primeira".equals(classe)) {

                            classe="Economica";
                        } else {

                            classe="Primeira";
                        }
                    } else {

                        //adicionar a relatório
                        System.out.println("O próximo voo parte em três horas.");
                        return -1;
                    }
                }
            }

        } else {

            System.out.println("Não há vagas para o voo "+voo.getCodigoVoo()+ "!");
            System.out.println("Usuário "+usuario.getNomeUsuario()+ " não pode ser adicionado ao voo!");
            return -1;
        }
    }else {

            System.out.println("Usuário não cadastrado!");
            return -1;
    }
    }
    
    public void mudancaDeAssento(Usuario usuario, Voo voo, int assento) {

        if("Primeira".equals(usuario.getCartao().getClasse())) {
            
            if(assento<6 && assento>0) {

                if(!voo.verificaAssentoNaPosicao(assento)) {

                    voo.trocaPosicoes(usuario.getCartao().getNumeroPoltrona(), assento);
                    CartaoEmbarque newCartao = usuario.getCartao();
                    newCartao.setNumeroPoltrona(assento);
                    usuario.setCartao(newCartao);
                    System.out.println("Mudou de assento!");
                } else {

                    System.out.println("Lugar ocupado!");
                }

            } else {

                System.out.println("Este assento não não pertence a sua classe!");
            }

        } else {

            if(assento<11 && assento>5) {

                if(!voo.verificaAssentoNaPosicao(assento)) {

                    voo.trocaPosicoes(usuario.getCartao().getNumeroPoltrona(), assento);
                    CartaoEmbarque newCartao = usuario.getCartao();
                    newCartao.setNumeroPoltrona(assento);
                    usuario.setCartao(newCartao);
                    System.out.println("Mudou de assento!");
                    
                } else {

                    System.out.println("Lugar ocupado!");
                }

            } else {

                System.out.println("Esse assento não pertence a sua classe!");
            }
        }
    }

    public void mudaDeClasse(Usuario usuario, Voo voo) {

        int posicaoDisponivel=voo.mostraDisponibilidadeDaOutraClasse(usuario.getCartao().getClasse());

        if(posicaoDisponivel>0) {

            voo.trocaPosicoes(usuario.getCartao().getNumeroPoltrona(), posicaoDisponivel);
            CartaoEmbarque cartao = usuario.getCartao();

            if("Primeira".equals(cartao.getClasse())) {
                cartao.setClasse("Economica");
            } else {
                cartao.setClasse("Primeira");
            }

            usuario.setCartao(cartao);
            
        } else {

            System.out.println("Não há posições disponíveis para troca de classe!");
        }


    }

    public int liberarAssento(Usuario usuario, Voo voo) {

        int posicao=usuario.getCartao().getNumeroPoltrona();

        voo.removePosicao(posicao);

        usuario.setCartao(null);

        System.out.println("Usuário "+ usuario.getNomeUsuario()+ " foi removido do voo!");

        return posicao;
    }
}
