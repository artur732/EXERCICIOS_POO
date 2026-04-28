public class App {
    public static void main(String[] args){
        
        Item coca = new Item("Coquinha gelada", 50, 5.00);
        Item cockie = new Item("Cockie da computa", 12, 7.50);
        Item cartoCone = new Item("Cone do mano da carto", 15, 7.00);
        Item bolo =  new Item("Crocolate", 8, 6.50);

        Mesa m1 = new Mesa(1, 0, 0, false, false);
        Mesa m2 = new Mesa(2, 0, 0, false, false);
        Mesa m3 = new Mesa(3, 0, 0, false, false);
        Mesa m4 = new Mesa(4, 0, 0, false, false);

        Pedido p1 = new Pedido(0);
        Pedido p2 = new Pedido(0);
        Pedido p3 = new Pedido(0);
        Pedido p4 = new Pedido(0);
        Pedido p5 = new Pedido(0);
        Pedido p6 = new Pedido(0);

        p1.novoPedido(bolo, 2);
        p2.novoPedido(coca, 3);
        p3.novoPedido(cockie, 7);
        p4.novoPedido(coca, 5);
        p5.novoPedido(cartoCone, 5);
        p6.novoPedido(cartoCone, 3);

        m1.chegouFregusia(2, p1);
        m1.adicionarPedido(p2);

        m2.chegouFregusia(5, p3);
        m2.adicionarPedido(p4);

        m3.chegouFregusia(4, p6);
        m3.adicionarPedido(p5);



        m1.liberaPedidos();
        m2.liberaPedidos();
        m3.liberaPedidos();

        m1.liberarMesa();
        m2.liberarMesa();
        m3.liberarMesa();

    }
}
