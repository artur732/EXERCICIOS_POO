public class App {

    public static void main(String[] args) {

        Universidade unesp = new Universidade();

        Departamento matematica = new Departamento("000", "00000-0000", "Matematica");

        Departamento computacao = new Departamento("001", "11111-1111", "Computacao");

        Departamento geografia = new Departamento("002", "22222-2222", "Geografia");

        Docente d1 = new Docente("333", "Jair", 5000, "Professor");

        Docente d2 = new Docente("355", "Jorge", 6000, "Professor");
        
        Docente d3 = new Docente("366", "Jailton", 5500, "Técnico");

        Funcionario f1 = new Funcionario("788", "Juaum", 7000);

        Funcionario f2 = new Funcionario("777", "Jose", 6000);

        Funcionario f3 = new Funcionario("799", "Jumbo", 5000);


        unesp.adicionarDepartamento(geografia);
        unesp.adicionarDepartamento(matematica);
        unesp.adicionarDepartamento(computacao);

        geografia.adicionarFuncionario(d1);
        matematica.adicionarFuncionario(f3);
        computacao.adicionarFuncionario(f2);
        geografia.adicionarFuncionario(f1);
        matematica.adicionarFuncionario(d2);
        computacao.adicionarFuncionario(d3);
        computacao.adicionarFuncionario(f3);
        geografia.adicionarFuncionario(d1);

        geografia.removerFuncionario(f3);
        geografia.removerFuncionario(f1);

        computacao.listaFuncionarios();

    }
}  
