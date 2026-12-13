package modelo;
import java.util.List;

//Este estado contara como viva y morira, si tiene menos de 2 o mas de 3 vecinos vivos.
public class EstadoViva extends Estado{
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
        int vecinosVivos = this.contarVecinosVivos(vecinos);
        if(vecinosVivos < 2 || vecinosVivos > 3)
            return this.estadoAlMorir;
        return this;
    }
}