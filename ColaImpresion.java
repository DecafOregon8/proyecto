/**
Edwin Ulises Pedrero Chavez
20/09/2026
**/
import java.util.Random;
import java.util.Scanner;

/**
 * Clase que simula el funcionamiento de una cola de impresión compartida.
 * Utiliza un arreglo circular para representar la estructura FIFO.
 */
public class ColaImpresion {

    // Atributos de la clase
    private String[] cola;
    private int frente;
    private int fin;
    private int cantidad;
    private final int CAPACIDAD;

    private static final String[] COMPUTADORAS = {"PC1", "PC2", "PC3", "PC4", "PC5"};

    /**
     * Constructor de la clase.
     * Inicializa el arreglo y define la capacidad máxima de la cola.
     * @param capacidad Número máximo de trabajos que la cola puede contener.
     */
    public ColaImpresion(int capacidad) {
        this.CAPACIDAD = capacidad;
        this.cola = new String[capacidad];
        this.frente = 0;
        this.fin = -1;
        this.cantidad = 0;
    }

    /**
     * Verifica si la cola alcanzó su capacidad máxima.
     */
    public boolean estaLlena() {
        return cantidad == CAPACIDAD;
    }

    /**
     * Verifica si la cola no tiene trabajos pendientes.
     */
    public boolean estaVacia() {
        return cantidad == 0;
    }

    /**
     * Selecciona al azar una PC (PC1 a PC5) y agrega su trabajo al final de la cola.
     * Si la cola está llena, muestra un mensaje de error en vez de agregar.
     */
    public void agregarTrabajo() {
        if (estaLlena()) {
            System.out.println("La cola de impresión está LLENA");
            return;
        }

        Random rand = new Random();
        String pc = COMPUTADORAS[rand.nextInt(COMPUTADORAS.length)];

        fin = (fin + 1) % CAPACIDAD;
        cola[fin] = pc;
        cantidad++;

        System.out.println(pc + " envió un trabajo a imprimir.");
        mostrarCola();
    }

    /**
     * Elimina el primer elemento de la cola (el más antiguo) y muestra
     * qué PC está siendo atendida. Si la cola está vacía, muestra un mensaje de error.
     */
    public void imprimirDocumento() {
        if (estaVacia()) {
            System.out.println("La cola de impresión está VACÍA");
            return;
        }

        String pc = cola[frente];
        frente = (frente + 1) % CAPACIDAD;
        cantidad--;

        System.out.println("Impresión " + pc);
    }

    /**
     * Muestra en consola todos los trabajos pendientes, en orden de atención.
     */
    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("La cola de impresión está VACÍA");
            return;
        }
        System.out.print("Cola actual: ");
        for (int i = 0; i < cantidad; i++) {
            int indice = (frente + i) % CAPACIDAD;
            System.out.print(cola[indice] + " ");
        }
        System.out.println();
    }

    /**
     * Método principal que ejecuta el menú interactivo para el usuario.
     */
    public static void main(String[] args) {
        ColaImpresion cola = new ColaImpresion(6);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENÚ DE LA COLA DE IMPRESIÓN ---");
            System.out.println("1. Agregar trabajo de impresión");
            System.out.println("2. Imprimir documento");
            System.out.println("3. Mostrar cola de impresión");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    cola.agregarTrabajo();
                    break;
                case 2:
                    cola.imprimirDocumento();
                    break;
                case 3:
                    cola.mostrarCola();
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
