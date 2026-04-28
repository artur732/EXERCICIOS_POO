public class AlunoAcademia {

    private String nome;
    private int idade;
    private double peso;
    private double altura;

    AlunoAcademia(String nome, int idade, double peso, double altura){
        this.nome=nome;
        this.idade=idade;
        this.peso=peso;
        this.altura=altura;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public double calculaIMC() {

        return (this.peso/(this.altura*this.altura));
    }
    
    public Boolean temDesconto() {

        if(this.idade<18) {

            return true;
        } else {
            return false;
        }
    }
}
