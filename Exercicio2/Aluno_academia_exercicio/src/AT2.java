public class AT2 {
    
    public static void main(String[] args) {

        AlunoAcademia a1 = new AlunoAcademia("Noel", 23, 118.77 , 2.70);
        AlunoAcademia a2 = new AlunoAcademia("Julia", 15,53, 1.7 );
        AlunoAcademia a3 = new AlunoAcademia("Márcia", 64, 78.77,1.75);

        System.out.print("Nome: "+ a1.getNome()+" IMC: "+ a1.calculaIMC()+", ");
        if(a1.temDesconto()) {
            System.out.println("Tem desconto!");
        } else {
            System.out.println("Sem desconto!");
        }

        System.out.print("Nome: "+ a2.getNome()+" IMC: "+ a2.calculaIMC()+", ");
        if(a2.temDesconto()) {
            System.out.println("Tem desconto!");
        } else {
            System.out.println("Sem desconto!");
        }

        System.out.print("Nome: "+ a3.getNome()+" IMC: "+ a3.calculaIMC()+", ");
        if(a3.temDesconto()) {
            System.out.println("Tem desconto!");
        } else {
            System.out.println("Sem desconto!");
        }
    }
}
