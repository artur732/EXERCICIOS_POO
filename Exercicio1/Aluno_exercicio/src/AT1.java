public class AT1{

    public static void main(String[] args) {

        Aluno a1 = new Aluno("77777", "Juaum", 10, 10, 10,0 );
        Aluno a2 = new Aluno("66666", "JoAna", 5, 10, 10, 10);
        Aluno a3 = new Aluno("55555", "Mario", 5, 5, 0, 2);

        a1.calcularMedia();
        a2.calcularMedia();
        a3.calcularMedia();


        System.out.print("Aluno :"+ a1.getNome()+", media:"+ a1.calcularMedia() +" situação: ");
    if(a1.estaAprovado()) {
        System.out.print("Aprovado!");
    } else {
        System.out.print("Reprovado!");
    }
     System.out.println();

    System.out.print("Aluno :"+ a2.getNome()+", media:"+ a2.calcularMedia()+" situação: ");
    if(a2.estaAprovado()) {
        System.out.print("Aprovado!");
    } else {
        System.out.print("Reprovado!");
    }
    System.out.println();

    System.out.print("Aluno :"+ a3.getNome()+", media:"+ a3.calcularMedia()+" situação: ");
    if(a3.estaAprovado()) {
        System.out.print("Aprovado!");
    } else {
        System.out.print("Reprovado!");
    }
    System.out.println();
    }


}
