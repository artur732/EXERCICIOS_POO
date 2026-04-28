public class App {
    public static void main(String[] args){

        Voo v1 = new Voo("001");
        Cadastro cadastro = new Cadastro();
        SistemaReserva sistema = new SistemaReserva();
        Relatorio relatorio = new Relatorio();

        Usuario u1 = new Usuario("Ana", "555.555", true);
        Usuario u2 = new Usuario("Márcia", "737.373", false);
        Usuario u3 = new Usuario("Flávio", "355.355", true);
        Usuario u4 = new Usuario("Antoni", "738.378", false);
        Usuario u5 = new Usuario("Melio", "755.373", false);
        Usuario u6 = new Usuario("Maria", "737.888", false);
        Usuario u7 = new Usuario("Mendes", "777.773", false);
        Usuario u8 = new Usuario("Ribeiro", "222.323", false);
        Usuario u9 = new Usuario("Beto", "737.111", true);
        Usuario u10 = new Usuario("Joao", "711.373", false);
        Usuario u11= new Usuario("Nirto", "754.322", false);
        Usuario u12= new Usuario("Mario", "737.47", true);

        sistema.cadastraUsuario(cadastro, u12);
        sistema.cadastraUsuario(cadastro, u11);
        sistema.cadastraUsuario(cadastro, u10);
        sistema.cadastraUsuario(cadastro, u9);
        sistema.cadastraUsuario(cadastro, u8);
        sistema.cadastraUsuario(cadastro, u7);
        sistema.cadastraUsuario(cadastro, u5);
        sistema.cadastraUsuario(cadastro, u4);
        sistema.cadastraUsuario(cadastro, u3);
        sistema.cadastraUsuario(cadastro, u2);
        sistema.cadastraUsuario(cadastro, u1);
        
        sistema.reservaLugar(v1, u1, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u2, relatorio, "Economica", cadastro);
        sistema.reservaLugar(v1, u3, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u4, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u5, relatorio, "Economica", cadastro);
        sistema.reservaLugar(v1, u6, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u7, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u8, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u9, relatorio, "Economica", cadastro);
        sistema.reservaLugar(v1, u10, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u11, relatorio, "Primeira", cadastro);
        sistema.reservaLugar(v1, u12, relatorio, "Primeira", cadastro);
 
        sistema.trocaPosicao(v1, u2, 5);
        sistema.trocaPosicao(v1, u2, 10);
        sistema.trocaClasse(v1, u3);
        sistema.removeDoVoo(v1, u1, relatorio);
        sistema.trocaClasse(v1, u2);

        cadastro.mostrarCadastrados();

        sistema.relataTudo(relatorio, v1);


    }
}
