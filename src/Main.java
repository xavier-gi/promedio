import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Comentario de una sola linea
        /*Comentario de varias lineas*/


        System.out.printf("Mi primer programa en java:)");


        //Clase de java para ingresar datos por teclado
        Scanner teclado = new Scanner(System.in);

        //Pedir el nombre del alumno
        System.out.println("Ingrese el nombre del alumno: ");
        String nombre = teclado.nextLine();

        //Pedir tres calificaciones
        System.out.println("Ingrese la calificacion de la tarea: ");
        Double tarea = teclado.nextDouble();

        System.out.println("Ingrese la calificacion de la evaluacion: ");
        Double evaluacion = teclado.nextDouble();

        System.out.println("Ingrese la calificacion de la proyecto: ");
        Double proyecto = teclado.nextDouble();

        //Calcular el promedio
        Double promedio = (tarea+evaluacion+proyecto)/3;

        //Mostrar los resultados en la pantalla
        System.out.println("El promedio del alumno " + nombre + " es: " +promedio);




        }
    }