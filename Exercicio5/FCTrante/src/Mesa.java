import java.util.ArrayList;

public class Mesa{

    private int numero;
    private int quantidadeClientes;
    private ArrayList<Pedido> listaDePedidos;
    private double totalAPagar;
    private boolean mesaAtiva;
    private boolean pedidoPendente;

    public Mesa(int numero, int quantidadeClientes, double totalAPagar, boolean mesaAtiva, boolean pedidoPendente) {

        this.numero=numero;
        this.quantidadeClientes=quantidadeClientes;
        this.listaDePedidos= new ArrayList<Pedido>();
        this.mesaAtiva=mesaAtiva;
        this.pedidoPendente=pedidoPendente;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero=numero;
    }

    public int getquantidadeDeClientes() {
        return this.quantidadeClientes;
    }

    public void setquantidadeDeClientes(int quantidadeClientes) {
        this.quantidadeClientes=quantidadeClientes;
    }

    public ArrayList<Pedido> getPedidos() {
        return this.listaDePedidos;
    }

    public void setPedidos(ArrayList<Pedido> listaDePedidos) {

        this.listaDePedidos=listaDePedidos;
    }

    public void adicionarPedido(Pedido pedido) {

        this.listaDePedidos.add(pedido);
        this.totalAPagar+=pedido.getPreco();
        
        System.out.println("Pedido adicionado! Conta Mesa "+ this.numero+ ": R$"+ totalAPagar);

    }

    public void chegouFregusia(int quantidadeClientes,Pedido pedido)  {

        setquantidadeDeClientes(quantidadeClientes);
        adicionarPedido(pedido);
        this.mesaAtiva=true;
        this.pedidoPendente=true;
    }

    public void liberarMesa() {

        this.listaDePedidos.clear();
        this.mesaAtiva=false;
        this.pedidoPendente=false;
        this.totalAPagar=0;

        System.out.println("Mesa "+getNumero()+" foi liberada!");
    }

    public boolean verificaPendentes() {

        if(this.listaDePedidos.isEmpty()) {

            return true;
        }

        return false;
    }

    public void liberaPedidos() {

        while(this.verificaPendentes()) {

            this.listaDePedidos.remove(0);
            System.out.println("Pedido da mesa" + this.getNumero()+ "liberado!");

        }

        this.pedidoPendente=false;

        System.out.println("Pedidos liberados!");
    }
}
