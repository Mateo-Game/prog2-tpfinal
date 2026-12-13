package modelo;
import java.util.List;

//Se guarda el estado actual y el proximo, para poder hacer la proxima generacion sin que alla problemas entre las celdas.
public class Celda{
    private Estado estadoActual, proximoEstado;

    public Celda(Estado eInicial){
        this.estadoActual = eInicial;
    }

    public boolean estaViva(){
        return this.estadoActual.estaViva();
    }

    public Estado getEstadoActual(){
        return this.estadoActual;
    }
    
    //Devuelve un boolean para ver si hizo un cambio o no.
    public boolean calcularProximoEstado(List<Celda> vecinos){
        boolean aux = false;
        this.proximoEstado = this.estadoActual.calcularProximoEstado(vecinos);
        if(!this.proximoEstado.equals(this.estadoActual))
            aux = true;
        return aux;
    }

    public void actualizarEstado(){
        if(this.proximoEstado != null)
            this.estadoActual = this.proximoEstado;
    }
}