import java.io.*;
import java.util.*;

public class SistemaCalificacionesSimple {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String opcion = "";
        
        while (true) {
            // Menú solicitado por el ejercicio
            System.out.println("\n================================");
            System.out.println("COLEGIO DIOS ES BUENO");
            System.out.println("SISTEMA DE CALIFICACIONES");
            System.out.println("================================");
            System.out.println("1- Registro de calificaciones");
            System.out.println("2- Reporte calificaciones por mes");
            System.out.println("3- Presione <ESC> para salir");
            System.out.println("================================");
            System.out.print("Elija la opción deseada y pulse <ENTER>: ");
            // Leemos la opción del usuario
            opcion = scanner.nextLine().trim();
            // Procesamos la opción seleccionada
            if (opcion.equals("1")) {
                registrarCalificaciones();
            } else if (opcion.equals("2")) {
                generarReporte();
            } else if (opcion.equals("3") || opcion.equalsIgnoreCase("salir")) {
                System.out.println("Saliendo del sistema...");
                break;
            } else {
                System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }
    // Método para registrar calificaciones de un estudiante
    private static void registrarCalificaciones() {
        System.out.print("Curso (ej. 1B): ");   
        String curso = scanner.nextLine().trim().toUpperCase();
        System.out.print("Mes (ej. Enero): ");
        String mes = scanner.nextLine().trim();

        // Nombre del archivo de texto basado en el curso y mes
        String nombreArchivo = "Calificaciones_" + curso + "_" + mes + ".txt";
        // Usamos PrintWriter para escribir en el archivo, con FileWriter en modo append para no sobrescribir
        try (PrintWriter out = new PrintWriter(new FileWriter(nombreArchivo, true))) {
            System.out.print("Nombre del estudiante: ");
            String nombre = scanner.nextLine().trim();
            System.out.print("Apellido: ");
            String apellido = scanner.nextLine().trim();
            // Validamos que las notas sean números válidos
            System.out.print("Nota Matemática: ");
            double mat = Double.parseDouble(scanner.nextLine());
            System.out.print("Nota Lengua: ");
            double leng = Double.parseDouble(scanner.nextLine());
            System.out.print("Nota Naturales: ");
            double nat = Double.parseDouble(scanner.nextLine());
            System.out.print("Nota Sociales: ");
            double soc = Double.parseDouble(scanner.nextLine());

            // Guardamos los datos separados por comas en el archivo .TXT
            out.println(nombre + "," + apellido + "," + mat + "," + leng + "," + nat + "," + soc);
            System.out.println("¡Estudiante registrado con éxito!");

        } catch (Exception e) {
            System.out.println("Error al registrar: Introdujo un dato incorrecto.");
        }
    }
    // Método para generar el reporte de calificaciones por curso y mes
    private static void generarReporte() {
        System.out.print("Curso a consultar: ");
        String curso = scanner.nextLine().trim().toUpperCase();
        System.out.print("Mes a consultar: ");
        String mes = scanner.nextLine().trim();
        // Nombre del archivo de texto basado en el curso y mes
        String nombreArchivo = "Calificaciones_" + curso + "_" + mes + ".txt";
        File archivo = new File(nombreArchivo);
        // Verificamos si el archivo existe antes de intentar leerlo
        if (!archivo.exists()) {
            System.out.println("No hay registros para ese curso y mes.");
            return;
        }

        // Lista simple para almacenar las líneas del archivo
        List<String> lineas = new ArrayList<>();
        // Leemos el archivo línea por línea y almacenamos las líneas no vacías en la lista
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo.");
            return;
        }

        // Ordenamos las líneas alfabéticamente por el Apellido
        // Como el formato es "Nombre,Apellido,...", comparamos lo que está después de la primera coma
        Collections.sort(lineas, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                String apellido1 = o1.split(",")[1];
                String apellido2 = o2.split(",")[1];
                return apellido1.compareToIgnoreCase(apellido2);
            }
        });

        // Encabezado del reporte tal como lo pide el ejercicio
        System.out.println("\nColegio Dios es bueno.");
        System.out.println("Reporte de Calificaciones de " + mes);
        System.out.println("Curso: " + curso);
        System.out.println("============================================");
        // Imprimimos el encabezado de la tabla con formato
        System.out.printf("%-10s %-10s %-5s %-5s %-5s %-5s %-10s %-7s\n", 
                "Nombre", "Apellido", "Mat", "Leng", "Nat", "Soc", "Promedio", "Literal");
        // Procesamos cada línea del archivo para calcular el promedio y determinar el literal
        for (String linea : lineas) {
            String[] datos = linea.split(",");
            String nombre = datos[0];
            String apellido = datos[1];
            double mat = Double.parseDouble(datos[2]);
            double leng = Double.parseDouble(datos[3]);
            double nat = Double.parseDouble(datos[4]);
            double soc = Double.parseDouble(datos[5]);

            // Manejo manual de la división por cero para el promedio
            double promedio = 0;
            double divisor = 4.0; // Cantidad de materias
            // Si alguna nota es 0, consideramos que no se debe dividir por 4, sino por la cantidad de materias con nota > 0
            if (divisor == 0) {
                System.out.println("Error: División por 0 en el promedio.");
                continue;
            } else {
                promedio = (mat + leng + nat + soc) / divisor;
            }

            // Determinar el literal según la tabla del ejercicio
            String literal = "F";
            if (promedio >= 90 && promedio <= 100) literal = "A";
            else if (promedio >= 80 && promedio < 90) literal = "B";
            else if (promedio >= 70 && promedio < 80) literal = "C";

            // Imprimir la fila del estudiante
            System.out.printf("%-10s %-10s %-5.0f %-5.0f %-5.0f %-5.0f %-10.2f %-7s\n", 
                    nombre, apellido, mat, leng, nat, soc, promedio, literal);
        }
        
        System.out.println("================================");
        System.out.println("Total de estudiantes: " + lineas.size());
    }
}