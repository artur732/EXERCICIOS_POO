public class Aluno{
    
    private String RA;
    private String Nome;
    private int N1;
    private int N2;
    private int P1;
    private int P2;

    Aluno(String RA,String Nome,int N1 ,int N2 ,int P1 ,int P2){

        this.RA=RA;
        this.Nome=Nome;
        this.N1=N1;
        this.N2=N2;
        this.P1=P1;
        this.P2=P2;
    }

    

    public String getRA() {
        return RA;
    }



    public void setRA(String rA) {
        RA = rA;
    }



    public String getNome() {
        return Nome;
    }



    public void setNome(String nome) {
        Nome = nome;
    }



    public int getN1() {
        return N1;
    }



    public void setN1(int n1) {
        N1 = n1;
    }



    public int getN2() {
        return N2;
    }



    public void setN2(int n2) {
        N2 = n2;
    }



    public int getP1() {
        return P1;
    }



    public void setP1(int p1) {
        P1 = p1;
    }



    public int getP2() {
        return P2;
    }



    public void setP2(int p2) {
        P2 = p2;
    }



    public double calcularMedia() {
        
        return (this.N1+this.N2+this.P1+this.P2)/4;
    }

    public Boolean estaAprovado() {

        if(this.calcularMedia()>=5) {
            return true;
        } else {
            return false;
        }
    }
}

