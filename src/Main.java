import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Main {

    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    static PrintStream out = System.out;

    static Pila_Caracteres pilaSimbolos = new Pila_Caracteres();

    public static void main(String[] args) throws IOException {
        menu();
    }

    // Menú principal
    public static void menu() throws IOException {

        int opcion;

        do {
            out.println("\nJuego de validación de caracteres");
            out.println("1. Analizar cadena");
            out.println("2. Salir");
            out.print("Seleccione una opción válida: ");
            opcion = Integer.parseInt(in.readLine());

            switch (opcion) {
                case 1:
                    analizarCadena();
                    break;

                case 2:
                    out.println("Programa finalizado.");
                    break;

                default:
                    out.println("La opción es inválida, por favor digite una opción correcta: ");
            }
        } while (opcion != 2);
    }

    // metodo para analizar si los caracteres son válidos
    public static void analizarCadena() throws IOException {

        pilaSimbolos.vaciar(); // Limpia la pila antes de iniciar el analisis

        out.print("Por favor ingrese la cadena de caracteres a analizar (por ejemplo: [ { () } ]): ");
        String cadenaIngresada = in.readLine();

        boolean esValida = true;

        for (int posicion = 0; posicion < cadenaIngresada.length(); posicion++) {

            char caracterActual = cadenaIngresada.charAt(posicion);

            // Si es un carácter de apertura, se apila
            if (caracterActual == '(' || caracterActual == '{' || caracterActual == '[') {
                pilaSimbolos.push(caracterActual);
            }

            // Si es un carácter de cierre, se valida
            else if (caracterActual == ')' || caracterActual == '}' || caracterActual == ']') {

                if (pilaSimbolos.estaVacia()) {
                    esValida = false;
                    break;
                }

                char simboloSuperior = pilaSimbolos.pop();

                if (!esParCorrecto(simboloSuperior, caracterActual)) {
                    esValida = false;
                    break;
                }
            }
        }

        // Si quedaron caracteres sin cerrar
        if (!pilaSimbolos.estaVacia()) {
            esValida = false;
        }

        if (esValida) {
            out.println("La cadena es válida.");
        } else {
            out.println("La cadena no es válida.");
        }
    }

    // Verifica si los símbolos corresponden correctamente
    public static boolean esParCorrecto(char apertura, char cierre) {

        return (apertura == '(' && cierre == ')') ||
                (apertura == '{' && cierre == '}') ||
                (apertura == '[' && cierre == ']');
    }
}