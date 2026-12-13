package consola;
import modelo.Tablero;

public class Simulador {
    private VistaConsola vista;

    public Simulador(VistaConsola vista){
        this.vista = vista;
    }

    private void pausar(int milisegundos) {
        if (milisegundos > 0) {
            try {
                Thread.sleep(milisegundos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    //Si maxGeneraciones es == 0, entonces se activa el modo infinito q se detiene cuando no haya mas generaciones posibles.
    public void simular(Tablero tablero, int maxGeneraciones, int pausaMs){
        int generacion = 0;
        boolean huboCambio = true;
        this.vista.mostrarTablero(tablero, generacion);
        while (huboCambio && (maxGeneraciones == 0 || generacion < maxGeneraciones)) {
            this.pausar(pausaMs);
            huboCambio = tablero.avanzarGeneracion();
            if(huboCambio){
                generacion++;
                this.vista.mostrarTablero(tablero, generacion);
            }
            else{
                this.vista.mostrarMensaje("El tablero no tuvo mas cambios, aqui termina el juego.");
            }
        }
    }

}