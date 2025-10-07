import java.io.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class LecturaEscritura {


    public static void anadirUsuarioComoTexto(Scanner sc, String ruta) {
        sc.nextLine();
        List<String> lineasArray = new ArrayList<>();
        String nuevoCodigo = "U100";
        //leemos el archivo y recorremos las lineas hasta el final, con un substring
        //recogemos el ultimo numero y  generamos el nuevo código
        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
            String linea;
            String ultimaLinea = null;

            while ((linea = reader.readLine()) != null) {
                lineasArray.add(linea);
                ultimaLinea = linea.trim();
            }
            System.out.println(lineasArray);
            if (ultimaLinea != null && !ultimaLinea.isEmpty()) {
                int primerEspacio = ultimaLinea.indexOf(" ");
                if (primerEspacio > 1) {
                    String numeroStr = ultimaLinea.substring(1, primerEspacio);
                    int numero = Integer.parseInt(numeroStr);
                    nuevoCodigo = "U" + (numero + 1);
                } else {
                    System.out.println("Incorrecto.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer para recuperar el ultimo ID.");
        }

        System.out.println("Añadiendo nuevo usuario con código: " + nuevoCodigo);


        //bucle para añadir aficiones o salir y guardar usuario
        List<String> aficiones = new ArrayList<>();
        int opcion = 0;

        while (opcion != -1) {
            System.out.println("\nSelecciona una opción:");
            System.out.println("1. Añadir afición");
            System.out.println("2. Salir y guardar usuario");
            System.out.print("Opción: ");

            String opcion2 = sc.nextLine();
            try {
                opcion = Integer.parseInt(opcion2);
            } catch (NumberFormatException e) {
                System.out.println("Opción no válida.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    System.out.print("Dime la afición a añadir: ");
                    String aficion = sc.nextLine().trim().toUpperCase();
                    if (!aficion.isEmpty()) {
                        aficiones.add(aficion);
                    } else {
                        System.out.println("La afición no puede estar vacía.");
                    }
                }
                case 2 -> opcion = -1;
                default -> System.out.println("Opcion incorrecta.");
            }
        }
        //si no se ha añadidido ningnuna afición, no se guarda el usuario
        if (aficiones.isEmpty()) {
            System.out.println("Usuario no guardado.");
            return;
        }
        Collections.sort(aficiones);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta, true))) {
            String linea = "\n" + nuevoCodigo + " " + String.join(" ", aficiones);

            writer.write(linea);

            System.out.println("Usuario añadido.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }


    public static void leerFichero(String ruta) {

        //leemos el fichero, y realizamos las comprobaciones necesarias sobre el
        File fichero = new File(ruta);

        if (!fichero.exists()) {
            System.out.println("El fichero no existe");
            return;
        }
        if (fichero.length() > 10000) {
            System.out.println("El fichero tiene un tamaño superior a 10KB");
            return;
        }
        /*
        * Lee el fichero linea por linea, las divide en partes separando por los espacios
        * comprobando que tiene al menos dos palabras (un id y una afición)
        * para poder mostrarlo como texto fácilmente legible, si la linea tine menos de 2 palabras pondrá
        * "Linea mal formada"
        * */
        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            System.out.println("Listado de personas:");
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.trim().split(" ");

                if (partes.length >= 2) {
                    String id = partes[0];

                    StringBuilder aficiones = new StringBuilder();
                    for (int i = 1; i < partes.length; i++) {
                        aficiones.append(partes[i]);
                        if (i < partes.length - 1) {
                            aficiones.append(", ");
                        }
                    }

                    System.out.println("ID: " + id + ", Aficiones: " + aficiones);
                } else {
                    System.out.println("Linea mal formada: " + linea);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }

    public static List<String> guardarLineas(String ruta) {
/*
* Este metodo lo utiliza comprobarConcordancias (realmente podria ser utilizado tambien para leer y quitar el otro yo creo)
* devuelve en una lista todas las líneas del .txt. En esta función no se realizan comprobaciones
*  ya que se realizan antes de que sea llamada esta función.
* */
        List<String> lineasArray = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
            String linea;
            String ultimaLinea = null;

            while ((linea = reader.readLine()) != null) {
                lineasArray.add(linea);
                ultimaLinea = linea.trim();
            }

        } catch (IOException e) {
            System.out.println("Error al leer.");
        }

        Collections.sort(lineasArray);
        return lineasArray;

    }


    public static void comprobarConcordancias(String ruta) {
        Scanner sc = new Scanner(System.in);
        File fichero = new File(ruta);
        //realizamos las comprobaciones sobre el fichero

        if (!fichero.exists()) {
            System.out.println("El fichero no existe");
            return;
        }
        if (fichero.length() > 10000) {
            System.out.println("El fichero tiene un tamaño superior a 10000 bytes (10Kb)");
            return;
        }

        //solicitamos a la anterior funcion la lista

        List<String> listaUsuarios = guardarLineas(ruta);

        //creamos las listas necesarias para luego poder guardar
        List<Integer> numerosAll = new ArrayList<>();
        List<String> concordancias = new ArrayList<>();

        //solicitamos un número válido de concordancias
        int nConcordancias;
        do {
            System.out.println("Dime el numero de concordancias mínimas a comprobar");
            nConcordancias = sc.nextInt();
            if (nConcordancias <= 0) {
                System.out.println("Nº de concordancias incorrecto, introduce un valor mayor que 0.");
            }
        } while (nConcordancias < 0);
        System.out.println("Debug");

        //busqueda de ultimo numero para ver hasta donde comprobar concordancias
        for (String listaUsuario : listaUsuarios) {
            numerosAll.add(Integer.parseInt(listaUsuario.substring(1, listaUsuario.indexOf(" "))));
        }
        //busqueda de concordancias (pareja de usuarios que minimo tenga ese número de aficiones en comun)

        //comprobaciones y debug
        int usuarioAComprobar = numerosAll.getFirst();
        int ultimoUsuario = numerosAll.getLast();
        System.out.println(usuarioAComprobar);

        //

        for (int i = 0; i < listaUsuarios.size(); i++) {
            String lineaA = listaUsuarios.get(i);
            int numeroA = Integer.parseInt(lineaA.substring(1, lineaA.indexOf(" ")));
            String[] aficionesA = lineaA.substring(lineaA.indexOf(" ") + 1).split(" ");

            for (int j = i + 1; j < listaUsuarios.size(); j++) {
                String lineaB = listaUsuarios.get(j);
                int numeroB = Integer.parseInt(lineaB.substring(1, lineaB.indexOf(" ")));
                String[] aficionesB = lineaB.substring(lineaB.indexOf(" ") + 1).split(" ");

                List<String> aficionesComunes = new ArrayList<>();
                for (String afA : aficionesA) {
                    for (String afB : aficionesB) {
                        if (afA.equalsIgnoreCase(afB)) {
                            aficionesComunes.add(afA);
                        }
                    }
                }

                if (aficionesComunes.size() >= nConcordancias) {
                    Collections.sort(aficionesComunes);
                    String lineaAInsertar = "U" + numeroA + " U" + numeroB + " " + String.join(" ", aficionesComunes);
                    concordancias.add(lineaAInsertar);

                }
            }
        }
        //System.out.println(concordancias);
        System.out.println("Concordancias ordenadas");
        concordancias.sort((a, b) -> {
            int comunesA = a.split(" ").length - 2;
            int comunesB = b.split(" ").length - 2;
            return Integer.compare(comunesB, comunesA);
        });
        System.out.println(concordancias);
        File ficheroConcordancias = new File("ficheroConcordancias.txt");
        if (!concordancias.isEmpty()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(ficheroConcordancias, false))) {

                for (String linea : concordancias) {
                    writer.write(linea);
                    writer.newLine();
                }
                System.out.println("Fichero de concordancias creado");

            } catch (IOException e) {
                System.out.println("Error al escribir en el archivo: " + e.getMessage());
            }
        }
    }
}




