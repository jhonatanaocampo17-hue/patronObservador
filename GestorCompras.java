import java.util.*;

class GestorCompras {
    private List<OyenteCompra> list = new ArrayList<>();

    public void add(OyenteCompra l){
        list.add(l);
    }

    public void notifyAll(double total){
        for(OyenteCompra l : list){
            l.update(total);
        }
    }
}
