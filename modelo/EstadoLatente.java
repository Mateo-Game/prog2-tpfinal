package modelo;
import java.util.List;

//Este estado contara como muerta, pero nacera si tiene exactamente 1 vecino vivo.
public class EstadoLatente extends Estado{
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
        if(this.contarVecinosVivos(vecinos) == 1){
            return this.estadoAlNacer;
        }
        return this;
    }
}