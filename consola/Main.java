package consola;
import java.io.FileNotFoundException;
import modelo.EstadoEnferma;
import modelo.EstadoLatente;
import modelo.EstadoMuerta;
import modelo.EstadoVivaConEnfermedad;
import modelo.Tablero;

public class Main {

    public static void main(String[] args) {
        TraductorEstados traductor = crearTraductor(); //Aca se crean los diferentes estados con su simbolo correspondiente.
        CargadorTablero cargador = new CargadorTablero(traductor);
        VistaConsola vista = new VistaConsola(traductor);
        Simulador simulador = new Simulador(vista);

        Tablero tablero = obtenerTableroInicial(vista, cargador);

        int generaciones = vista.pedirEnteroMinimo("Cantidad de generaciones (0 para infinito): ", 0);
        int pausaMs = vista.pedirEnteroMinimo("Pausa entre generaciones en ms (ej. 500): ", 0);

        simulador.simular(tablero, generaciones, pausaMs);
        vista.cerrar();
    }

    private static TraductorEstados crearTraductor() {
        EstadoMuerta muerta = new EstadoMuerta();
        EstadoVivaConEnfermedad viva = new EstadoVivaConEnfermedad(0.25);
        EstadoEnferma enferma = new EstadoEnferma();
        EstadoLatente latente = new EstadoLatente();

        viva.setEstadoAlMorir(muerta);
        viva.setEstadoEnferma(enferma);
        muerta.setEstadoAlNacer(viva);
        latente.setEstadoAlNacer(viva);
        enferma.setEstadoAlMorir(muerta);

        TraductorEstados traductor = new TraductorEstados();
        traductor.registrar(muerta, '.');
        traductor.registrar(viva, 'X');
        traductor.registrar(enferma, 'E');
        traductor.registrar(latente, 'L');

        return traductor;
    }

    private static Tablero obtenerTableroInicial(VistaConsola vista, CargadorTablero cargador) {
        Tablero tablero = null;

        while (tablero == null) {
            vista.mostrarMensaje("=== JUEGO DE LA VIDA ===");
            vista.mostrarMensaje("1. Cargar tablero desde archivo");
            vista.mostrarMensaje("2. Generar tablero aleatorio");
            int opcion = vista.pedirEntero("Elegi una opcion: ");

            if (opcion == 1) {
                String ruta = vista.pedirTexto("Ingresa la ruta del archivo: ");
                try {
                    tablero = cargador.cargarDesdeArchivo(ruta);
                } catch (FileNotFoundException e) {
                    vista.mostrarMensaje("No se encontro el archivo en: " + new java.io.File(ruta).getAbsolutePath());
                } catch (IllegalArgumentException e) {
                    vista.mostrarMensaje("Error en el archivo: " + e.getMessage());
                }
            } else if (opcion == 2) {
                int filas = vista.pedirEnteroMinimo("Cantidad de filas: ", 1);
                int columnas = vista.pedirEnteroMinimo("Cantidad de columnas: ", 1);
                tablero = cargador.cargarAleatorio(filas, columnas);
            } else {
                vista.mostrarMensaje("Opcion invalida. Intenta de nuevo.");
            }
        }

        return tablero;
    }
}