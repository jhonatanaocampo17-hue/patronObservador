public class Main {
    public static void main(String[] args) {

        // Decorador (precio ajustado)
        Carrito cart = new EnvioDecorador(new ImpuestoDecorador(new CarritoBasico()));
        double total = cart.total();
        System.out.println("Total final: " + total);

        // Observador (notificaciones)
        GestorCompras subject = new GestorCompras();
        subject.add(new NotificadorEmail());
        subject.add(new GeneradorFactura());

        subject.notifyAll(total);
    }
}


