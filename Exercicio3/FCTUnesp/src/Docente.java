public class Docente extends Funcionario {

    
    private String funcao;

    public Docente(String codigo, String nome, double salario,  String funcao) {

        super(codigo, nome, salario);

        this.funcao=funcao;
        
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public void consultarFuncionario() {

        System.out.println("Nome: "+this.getNome());

        System.out.println("Codigo: "+this.getCodigo());

        System.out.println("Salario: R$"+this.getSalario());

        System.out.println("Funcao: "+this.getFuncao());
    }
    
}
