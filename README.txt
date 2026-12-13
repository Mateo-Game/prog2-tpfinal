TP FINAL - JUEGO DE LA VIDA

Este trabajo es una implementacion en Java del Juego de la Vida,
sumando los estados nuevos (celulas enfermas y latentes). El programa corre 
por consola y deja cargar un tablero desde un archivo de texto o generar uno
aleatorio.


COMO ESTA ORGANIZADO EL PROYECTO

El codigo esta dividido en dos paquetes para separar la logica del juego de
la parte de consola y archivos:

modelo: tiene toda la logica del juego (Estado y sus subclases, Celda y Tablero). 
	Aca no hay ningun System.out ni lectura de archivos, solo reglas.

consola: maneja todo lo que ve o ingresa el usuario (Main, VistaConsola, Simulador, CargadorTablero, TraductorEstados y RegistroEstado).

ejemplos: carpeta con los archivos .txt de prueba para cargar tableros ya armados, al lado estan las dimensiones de los tableros.
	(ejemplo.txt (5x5), ejemplo2.txt (7x5), ejemplo3.txt (3x7) y ejemplo4.txt (10x10))
DECISIONES DE DISENO

Jerarquia de Estados: cada tipo de estado (viva, muerta, latente, etc.) es una subclase de Estado y sabe
			si cuenta como viva y cual va a ser su proximo estado segun sus vecinos.
			Asi evite llenar Celda o Tablero de ifs preguntando de que tipo es cada una.

Extension sin tocar la base: para la segunda parte agregue EstadoEnferma,
			EstadoLatente y EstadoVivaConEnfermedad (que hereda de EstadoViva) sin
			tener que modificar Tablero, Celda ni los estados originales.

Actualizacion en dos pasadas: cuando avanza una generacion, el Tablero
			primero calcula el proximo estado de todas las celdas usando los datos
			actuales y antes de actualizar los Estados, verifica si hubo algun cambio,
			si lo hubo ahi recien aplica los cambios a todas juntas. Si no actualizaramos en dos pasadas
			los Estados de las celdas estarian alterando el cambio de las celdas vecinas.

Traduccion de simbolos: en vez de guardar caracteres dentro del modelo,
			TraductorEstados y RegistroEstado relacionan cada Estado con su letra.
			Eso sirve tanto para leer los archivos .txt como para dibujar el tablero
			en consola y generar tableros aleatorios.

Manejo de errores: si se pasan dimensiones invalidas, una ruta que no existe o un archivo mal armado,
			el modelo y CargadorTablero lanzan excepciones. VistaConsola y Main las atrapan,
			avisan que salio mal y dejan volver a intentar sin que se corte el programa.


SIMBOLOS Y REGLAS

  .  = Muerta (no cuenta como viva). Nace si tiene exactamente 3 vecinos vivos.
  X  = Viva con enfermedad (cuenta como viva). Tiene 25% de probabilidad de
        enfermarse (pasar a E). Si no se enferma, sigue la regla clasica:
        sobrevive con 2 o 3 vecinos vivos, si no, muere.
  E  = Enferma (cuenta como viva). En la generacion siguiente muere siempre.
  L  = Latente (no cuenta como viva). Pasa a viva si tiene exactamente 1 vecino vivo, si no, queda igual.

FORMATO DE LOS ARCHIVOS DE EJEMPLO

Los archivos .txt tienen que seguir esta estructura:
	Primera linea: cantidad de filas y columnas separadas por un espacio.
	Lineas siguientes: una linea por fila con los simbolos pegados, sin espacios en el medio, usando solo '.', 'X', 'E' o 'L'.

Ejemplo (5x5):
5 5
....L
EEEEE
.....
XXXXX
.....


COMO EJECUTARLO

Desde VS Code: abrir la carpeta tpfinal, ir a la parte consola/Main.java y darle Run.

Al arrancar aparece un menu para elegir:
  1. Cargar un tablero desde archivo (ej: ejemplos/ejemplo3.txt)
  2. Generar un tablero aleatorio indicando filas y columnas

Despues pide cuantas generaciones simular (si pones 0 corre en modo infinito)
y la pausa en milisegundos entre una generacion y otra. Si en alguna vuelta
no cambia ninguna celda, la simulacion termina sola.

Alumno: Mateo Mattioli