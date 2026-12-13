package modelo;
import java.util.List;
//Aca es para calcular la probabilidad de que una celda Viva se enferme y dependiendo que salga, hace que se devuelva el Estado estadoEnferma, o
//Le deja que lo resuelva su padre, que es EstadoViva.
public class EstadoVivaConEnfermedad extends EstadoViva{
    private Estado estadoEnferma;
    private double probabilidadDeEnfermarse;

    public EstadoVivaConEnfermedad(double probabilidad){
        if(probabilidad <0 || probabilidad > 1)
            throw new IllegalArgumentException("La probabilidad tiene que ser entre 0 y 1");
        this.probabilidadDeEnfermarse = probabilidad;
    }

    public void setEstadoEnferma(Estado e){
        this.estadoEnferma = e;
    }

    @Override
    public Estado calcularProximoEstado(List<Celda> vecinos){
        if(Math.random() < this.probabilidadDeEnfermarse)
            return this.estadoEnferma;
        return super.calcularProximoEstado(vecinos);
    }
}