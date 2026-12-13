package modelo;
import java.util.List;
import java.util.ArrayList;

public class Tablero{
    private Celda[][] celdas;
    private int filas, columnas;

    public Tablero(int filas, int columnas){
        if(filas < 1 || columnas < 1)
            throw new IllegalArgumentException("Las dimensiones deben ser mayores a 0.");
        this.filas = filas;
        this.columnas = columnas;
        this.celdas = new Celda[this.filas][this.columnas];
    }

    public int getFilas(){
        return this.filas;
    }

    public int getColumnas(){
        return this.columnas;
    }

    public void setEstadoCelda(int f, int c, Estado e){
        if(!this.esPosicionValida(f, c))
            throw new IllegalArgumentException("Posición fuera del tablero.");
        celdas[f][c] = new Celda (e);
    }

    public Estado getEstadoCelda(int f, int c){
        if(!this.esPosicionValida(f, c))
            throw new IllegalArgumentException("Posición fuera del tablero.");
        return celdas[f][c].getEstadoActual();
    }
    //Aca se actuliza el proximo estado de las celdas
    // y se comprueba si hubo cambios o no, antes de llamar al metodo que se encarga de actualizar los estados de las celdas.
    public boolean avanzarGeneracion(){
        boolean huboCambio = false;
        for(int i = 0; i < this.filas; i++){
            for(int j = 0; j < this.columnas; j++){
                if(celdas[i][j].calcularProximoEstado(this.buscarVecinos(i, j)))
                    huboCambio = true;
            }
        }
        if(huboCambio)
            this.actualizarCeldas();
        return huboCambio;
    }

    private List<Celda> buscarVecinos(int f, int c){
        List<Celda> vecinos = new ArrayList<>();
        for(int i = f-1; i <= f+1; i++){
            for(int j = c-1; j <= c+1; j++){
                if (this.esPosicionValida(i, j) && !(i == f && j == c))
                    vecinos.add(this.celdas[i][j]);
            }
        }
        return vecinos;
    }

    private void actualizarCeldas(){
        for(int i = 0; i < this.filas; i++){
            for(int j = 0; j < this.columnas; j++){
                celdas[i][j].actualizarEstado();
            }
        }
    }

    private boolean esPosicionValida(int i, int j){
        if(i >= 0 && i < this.filas && j >= 0 && j < this.columnas)
            return true;
        return false;
    }
}