class ImpuestoDecorador extends CarritoDecorador {
    public ImpuestoDecorador(Carrito c){
        super(c);
    }

    public double total(){
        return super.total() + 1.10; // +10%
    }
}
