package modelo;
import java.util.List;

public abstract class Estado{
    //Este metodo es para que devuelva la manera en la que se contara en el tablero, cada estado.
    public abstract boolean estaViva();
    //Este metodo es para saber cual sera el proximo estado de una celda dependiendo su estado.
    public abstract Estado calcularProximoEstado(List<Celda> vecinos);
    
    //Este metodo es para saber quienes de los vecino de esa celda estan vivos.
    protected int contarVecinosVivos(List<Celda> vecinos){
        int aux = 0;
        for(Celda c : vecinos){
            if(c.estaViva())
                aux += 1;
        }
        return aux;
    }

    //Se redefine el equals, para que se comparen entre clases y no si son el mismo objeto.
    @Override
    public boolean equals(Object otro){
        if(otro == null)
            return false;
        if(this == otro)
            return true;
        return this.getClass().equals(otro.getClass());
    }
}