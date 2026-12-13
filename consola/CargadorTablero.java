package consola;
import modelo.Estado;
import modelo.Tablero;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CargadorTablero {
    private TraductorEstados traductor;
    
    public CargadorTablero(TraductorEstados t){
        this.traductor = t;
    }

    public Tablero cargarAleatorio(int filas, int columnas){
        Tablero tablero = new Tablero(filas, columnas);
        for(int i = 0; i < filas; i++){
            for(int j = 0; j < columnas; j++){
                tablero.setEstadoCelda(i, j, this.traductor.obtenerEstadoAleatorio());
            }
        }
        return tablero;
    }
    //Se espera que sea un archivo .txt, que en el primer renglon tenga las dimensiones del tablero separadas
    // y que el resto de lineas sean los diferentes estados, respetando sus simbolos y manteniendo la dimensiones del tablero.
    public Tablero cargarDesdeArchivo(String ruta) throws FileNotFoundException{
        Scanner lector = new Scanner(new File(ruta));
        if(!lector.hasNextInt()){
            lector.close();
            throw new IllegalArgumentException("No es un numero.");
        }
        int filas = lector.nextInt();
        if(!lector.hasNextInt()){
            lector.close();
            throw new IllegalArgumentException("No es un numero");
        }
        int columnas = lector.nextInt();
        if(lector.hasNextLine())
            lector.nextLine();
        Tablero tablero = new Tablero(filas, columnas);
        for(int i = 0; i < filas; i++){
            if(!lector.hasNextLine()){
                lector.close();
                throw new IllegalArgumentException("No hay suficientes filas");
            }
            String linea = lector.nextLine().trim();
            if(linea.length() != columnas){
                lector.close();
                throw new IllegalArgumentException("Se produjo un error con la cantidad de columnas");
            }
            for(int j = 0; j < columnas; j++){
                char c = linea.charAt(j);
                Estado e = traductor.obtenerEstado(c);
                tablero.setEstadoCelda(i, j, e);
            }
        }
        lector.close();
        return tablero;
    }
}