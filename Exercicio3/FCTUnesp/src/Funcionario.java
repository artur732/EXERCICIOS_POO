public class Funcionario {

    protected String codigo;
    protected String nome;
    protected double salario;
    protected boolean adicionado;

    

    public Funcionario(String codigo, String nome, double salario) {
        this.codigo = codigo;
        this.nome = nome;
        this.salario = salario;
        this.adicionado=false;
    }


    public void consultarFuncionario() {

        System.out.println("Nome: "+this.getNome());

        System.out.println("Codigo: "+this.getCodigo());

        System.out.println("Salario: R$"+this.getSalario());
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }


    public boolean isAdicionado() {
        return adicionado;
    }


    public void setAdicionado(boolean adicionado) {
        this.adicionado = adicionado;
    }

    
}
