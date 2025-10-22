package biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¡Bienvenidos al sistema de Bilioteca!");
        System.out.println("Ingrese el titulo del libro: ");
        String titulo = sc.nextLine();
        System.out.println("Ingrese el autor del libro: ");
        String autor = sc.nextLine();
        System.out.println("Ingrese el ISBN del libro: ");
        String isbn = sc.nextLine();
        Libro lib = new Libro(titulo, autor,isbn);

        System.out.println("\nOpciones ");
        System.out.println("1. Prestar libro");
        System.out.println("2. Devolver libro");
        System.out.println("3. Mostrar informacion");
        System.out.println("4. Salir");
        System.out.println("Seleccione una opcion: ");
        try{
            int opcion = sc.nextInt();
            switch(opcion){
                case 1:
                    lib.prestar();
                    break;
                case 2:
                    lib.devolver();
                    break;
                case 3:
                    lib. mostrarInfo();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Ingrese el numero válido.");
        }
        sc.close();


    }
}
