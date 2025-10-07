
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.*;


public class menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ruta = "nuevoArchivo.txt";
        boolean controlador = false;
        //comprobamos que la ruta introducida tenga el formato correcto
        while (!controlador) {
            System.out.println("Por favor, introduce la ruta del archivo .txt");
            ruta = sc.nextLine();
            if (ruta == null || !ruta.endsWith(".txt")) {
                System.out.println("La ruta que ha introducido no es correcta.");
            } else {
                controlador = true;
            }
        }


        int opcion = -2;



//menu de opciones en bucle hasta que se pulsa 4
            while (opcion != -1) {
                System.out.println("Selecciona una de estas opciones\n" +
                        "1: AÑADIR USUARIO\n" +
                        "2: MOSTRAR FICHERO\n" +
                        "3: GENERAR FICHERO DE CONCORDANCIAS\n" +
                        "4: SALIR\n");
                try {
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1 -> LecturaEscritura.anadirUsuarioComoTexto(sc, ruta);

                    case 2 -> LecturaEscritura.leerFichero(ruta);

                    case 3 -> LecturaEscritura.comprobarConcordancias(ruta);

                    case 4 -> {
                        System.out.println("Sliendo de la aplicación");
                        System.exit(0);
                    }


                }
                }catch (InputMismatchException e){
                    System.out.println("Introduce el tipo de parametro correcto");
                }

            }

    }

}
