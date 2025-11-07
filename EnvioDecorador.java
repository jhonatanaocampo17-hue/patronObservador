class EnvioDecorador extends CarritoDecorador {
    public EnvioDecorador(Carrito c){
        super(c);
    }

    public double total(){
        return super.total() + 8; // +5
    }
}
