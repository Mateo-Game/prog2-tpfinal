package modelo;
import java.util.List;

//Este estado contara como muerta, pero nacera si tiene 3 vecinos vivos.
public class EstadoMuerta extends Estado{
    private Estado estadoAlNacer;

    public void setEstadoAlNacer(Estado e){
        this.estadoAlNacer = e;
    }

    @Override
    public boolean estaViva(){
        return false;
    }

    @Override
    public Estado calcularProximoEstado(List<Celda> vecinos){
        if(this.contarVecinosVivos(vecinos) == 3)
            return this.estadoAlNacer;
        return this;
    }
}