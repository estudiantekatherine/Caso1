public class Pila_Caracteres {

    // Atributo
    private Nodo_Caracter tope;

    // Constructor
    public Pila_Caracteres() {
        tope = null;
    }

    // Verifica si la pila está vacía
    public boolean estaVacia() {
        return tope == null;
    }

    // push - inserta el carácter a la pila
    public void push(char simboloNuevo) {
        Nodo_Caracter nuevoNodo = new Nodo_Caracter(simboloNuevo);
        nuevoNodo.siguiente = tope;
        tope = nuevoNodo;
    }

    // pop - extrae el carácter superior
    public char pop() {
        if (estaVacia()) {
            return '\0';
        }

        char simboloExtraido = tope.simbolo;
        tope = tope.siguiente;
        return simboloExtraido;
    }

    // peek - consulta el carácter superior sin eliminarlo
    public char peek() {
        if (estaVacia()) {
            return '\0';
        }
        return tope.simbolo;
    }

    // Vacía la pila
    public void vaciar() {
        tope = null;
    }
}