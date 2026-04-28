import java.util.ArrayList;

public class Departamento {
    
    private String codigo;
    private String telefone;
    private String nome;
    private ArrayList<Funcionario> funcionarios;

    public Departamento(String codigo, String telefone, String nome) {

        this.codigo=codigo;
        this.telefone=telefone;
        this.nome=nome;
        this.funcionarios= new ArrayList<Funcionario>();
    }


    public void adicionarFuncionario(Funcionario funcionario) {

        if(!this.funcionarios.contains(funcionario) && !funcionario.isAdicionado()) {

            this.funcionarios.add(funcionario);

            System.out.println("Funcionário "+ funcionario.getNome()+" foi adicionado ao departamento "+ this.getNome());
            funcionario.setAdicionado(true);
        } else {

            System.out.println("Funcionário já está no departamento ou já está em outro departamento!");
        }
    }

    public void removerFuncionario(Funcionario funcionario) {

        if(this.funcionarios.contains(funcionario)) {

            this.funcionarios.remove(funcionario);

            funcionario.setAdicionado(false);

            System.out.println("Funcionário "+ funcionario.getNome()+" foi removido do departamento "+ this.getNome());
        } else {

            System.out.println("Funcionário não pertence ao departamento!");
        }
    }

    public void consultarInformacoes() {

        System.out.println("Código: "+ this.getCodigo());

        System.out.println("Nome: "+ this.getNome());

        System.out.println("Telefone: "+this.getTelefone());

        this.listaFuncionarios();
    }

    public void listaFuncionarios() {

        if(!this.funcionarios.isEmpty()) {

            System.out.println("Lista de funcionários do departamento "+this.getNome()+": ");

            for(Funcionario f: funcionarios) {

                System.out.println(f.getNome());
            }

        }
    }

    public void setCodigo(String codigo) {

        this.codigo=codigo;
    }

    public String getCodigo() {

        return this.codigo;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(ArrayList<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    


}
