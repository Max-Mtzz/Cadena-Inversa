//Código elaborado por Max Martínez
import java.util.Scanner;

public class App {
    //Creamos la funcion invertir que movera de lugar sin el primer caracter
    public static String invertir(String cadena){
        if(cadena.isEmpty()) return cadena;

        //Crea una sub cadena y le asigna el primer caracter al final
        return invertir(cadena.substring(1)) + cadena.charAt(0);
    }
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);

        String palabra;

        //Pedimos que ingresen la cadena
        System.out.println("Ingresa una cadena a invertir:");
        palabra = leer.nextLine();

        //Invertimos e imprimimos
        System.out.println(invertir(palabra));
    }
}
