package modelo;
import java.util.List;

//Este estado contara como viva, pero morira en su proxima generacion.
public class EstadoEnferma extends Estado{
    private Estado estadoAlMorir;

    public void setEstadoAlMorir(Estado e){
        this.estadoAlMorir = e;
    }

    @Override
    public boolean estaViva(){
        return true;
    }

    @Override
    public Estado calcularProximoEstado(List<Celda> vecinos){
        return this.estadoAlMorir;
    }
}