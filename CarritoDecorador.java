abstract class CarritoDecorador implements Carrito {
    protected Carrito cart;

    public CarritoDecorador(Carrito c){
        cart = c;
    }
    public double total(){
        return cart.total();
    }
}

