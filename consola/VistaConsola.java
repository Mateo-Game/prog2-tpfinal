package consola;
import modelo.Tablero;
import java.util.Scanner;

public class VistaConsola{
    private TraductorEstados traductor;
    private Scanner teclado;

    public VistaConsola(TraductorEstados t){
        this.traductor = t;
        this.teclado = new Scanner(System.in);
    }

    public void  mostrarMensaje(String mensaje){
        System.out.println(mensaje);
    }

    public void mostrarTablero(Tablero tablero, int generacion){
        System.out.println("Generacion "+generacion);
        for(int i = 0; i < tablero.getFilas(); i++){
            for(int j = 0; j < tablero.getColumnas(); j++){
                System.out.print(this.traductor.obtenerSimbolo(tablero.getEstadoCelda(i, j))+" ");
            }
            System.out.println();
        }
    }

    public String pedirTexto(String mensaje){
        System.out.println(mensaje);
        return this.teclado.nextLine().trim();
    }

    public int pedirEntero(String mensaje){
        boolean valido = false;
        int numero = 0;
        while (!valido) {
            System.out.print(mensaje);
            try {
                numero = Integer.parseInt(this.teclado.nextLine().trim());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: tenes que ingresar un numero entero valido.");
            }
        }
        return numero;
    }

    public int pedirEnteroMinimo(String mensaje, int minimo){
        int numero = pedirEntero(mensaje);
        while(numero < minimo){
            System.out.println("El numero tiene que ser mayor o igual a "+ minimo);
            numero = pedirEntero(mensaje);
        }
        return numero;
    }

    public void cerrar(){
        this.teclado.close();
    }
}