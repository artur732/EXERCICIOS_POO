import java.util.ArrayList;

public class Pedido {

    private double preco;
    private ArrayList<Item> itens;


    public Pedido(double preco) {

        this.preco=preco;
        this.itens = new ArrayList<Item>();
    }

    public double getPreco() {
        return this.preco;
    }

    public void setItens(ArrayList<Item> itens) {

        this.itens=itens;
    }

    public ArrayList<Item> getItens() {
        return this.itens;
    }

    public void novoPedido(Item item, int quantidade) {

        if(quantidade<=item.getQuantidade()) {

            for(int i=0;i<quantidade;i++) {

                this.itens.add(item);

                this.preco += item.getValorUnitario();    
        }

            item.atualizaQuantidade(quantidade);

        } else {

            System.out.println("Há "+ item.getQuantidade() + "unidades disponiveis no estoquee!");

        }

    }



}
