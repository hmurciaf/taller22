/*
 * ACTIVIDAD 'taller22':
 * Solo debe modificar la clase ListaEnlazada agregando los métodos
 * requeridos para completar la actividad. Debe realizar un commit por cada
 * método agregado, describiendo clara y brevemente su objetivo, aplicando
 * además la documentación JavaDoc dentro del código de programa.
 * El código de programa agregado debe incluir al menos cuatro métodos nuevos,
 * incluyendo los referidos 'llenaSinRepetir' e 'itemFaltante'.
 * El hecho de modificar cualquier otra parte del código invalidará la
 * actividad con nota definitiva de cero punto cero (0.0)
 * 
 * Video tutorial de como crear y generar la documentación JavaDoc:
 *    https://www.youtube.com/watch?v=KChdcRscFt0
 */
import java.util.Scanner;

class ListaEnlazada {
    static class Nodo {
        private int dato;
        private Nodo proximo;

        /**
         * Método constructor de la clase Nodo para crear sus instancias
         * @param dato Valor entero requerido para ser asignado al atributo dato de Nodo
         */
        Nodo(int dato) {
            setDato(dato);
            setProximo(null);
        }
        /**
         * Retorna el valor entero del atributo dato
         * @param Ninguno
         * @return int valor entero correspondiente al atributo dato
         */
        int getDato() { return dato; }
        
        void setDato(int dato) {
            this.dato = dato;
        }
        Nodo getProximo() { return proximo; }
        void setProximo(Nodo proximo) {
            this.proximo = proximo;
        }
    }
    private Nodo cabeza;
    private int tamanio;
}

public class Faltantes {
    private static Scanner scn = new Scanner(System.in);

    public static void main(String[] args) {
        ListaEnlazada lis = new ListaEnlazada();
        System.out.println("Tamaño lista? ");
        int n = scn.nextInt();
        lis.llenaSinRepetir(n); // inserta n-1 elementos aleatorios entre 1 y n (sin repetir)
        int f = lis.itemFaltante();  // obtiene el elemento faltante en la lista
        System.out.println("\nElemento faltante: " + f);
    }
}
