package consola;
import modelo.Estado;
import java.util.List;
import java.util.ArrayList;

public class TraductorEstados {
    private List<RegistroEstado> registros;

    public TraductorEstados(){
        this.registros = new ArrayList<>();
    }

    public void registrar(Estado e, char s){
        registros.add(new RegistroEstado(e, s));
    }

    public Estado obtenerEstado(char s) {
    Estado encontrado = null;
    int i = 0;
    while (i < this.registros.size() && encontrado == null) {
        if (this.registros.get(i).getSimbolo() == s) {
            encontrado = this.registros.get(i).getEstado();
        }
        i++;
    }
    if (encontrado == null) {
        throw new IllegalArgumentException("Simbolo desconocido: " + s);
    }
    return encontrado;
}

    public char obtenerSimbolo(Estado e) {
    char simbolo = '?';
    boolean encontrado = false;
    int i = 0;
    while (i < this.registros.size() && !encontrado) {
        if (this.registros.get(i).getEstado().equals(e)) {
            simbolo = this.registros.get(i).getSimbolo();
            encontrado = true;
        }
        i++;
    }
    return simbolo;
}

    public Estado obtenerEstadoAleatorio(){
        int indice = (int) (Math.random() * this.registros.size());
        return this.registros.get(indice).getEstado();
    }
}