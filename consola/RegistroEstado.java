package consola;
import modelo.Estado;

//Se encarga de la relacion de estado - sibolo.
public class RegistroEstado {
    private Estado estado;
    private char simbolo;

    public RegistroEstado(Estado e, char s){
        this.estado = e;
        this.simbolo = s;
    }

    public Estado getEstado(){
        return this.estado;
    }

    public char getSimbolo(){
        return this.simbolo;
    }
}