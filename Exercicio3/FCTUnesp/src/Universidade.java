import java.util.ArrayList;

public class Universidade {

    private ArrayList<Departamento> departamentos;

    public Universidade() {

        this.departamentos= new ArrayList<Departamento>();
    }

    public ArrayList<Departamento> getDepartamentos() {
        return departamentos;
    }
    
    public void adicionarDepartamento(Departamento departamento) {

        if(!this.departamentos.contains(departamento)) {

            this.departamentos.add(departamento);
        } else {

            System.out.println("Departamento já existe!");
        }
    }

    public void removerDepartamento(Departamento departamento) {

        if(this.departamentos.contains(departamento)) {

            this.departamentos.remove(departamento);
            System.out.println("Departamento removido!");

        } else {

            System.out.println("Departamento não está na univerdiade!");
        }
    }
}
