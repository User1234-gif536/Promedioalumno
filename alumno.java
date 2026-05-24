import java.util.Scanner;

public class alumno {

    String nombreAlumno;
    double materias[] = new double[5];

    public alumno(String nom, double calif[]) {

        nombreAlumno = nom;
        materias = calif;
    }

    double promedio(double arreglo[]) {

        double total = 0;

        for(int x = 0; x < arreglo.length; x++) {

            total = total + arreglo[x];
        }

        return total / arreglo.length;
    }

    char calificacionFinal(double prom) {

        char letra;

        if(prom <= 50) {

            letra = 'F';
        }

        else if(prom >= 51 && prom <= 60) {

            letra = 'E';
        }

        else if(prom >= 61 && prom <= 70) {

            letra = 'D';
        }

        else if(prom >= 71 && prom <= 80) {

            letra = 'C';
        }

        else if(prom >= 81 && prom <= 90) {

            letra = 'B';
        }

        else {

            letra = 'A';
        }

        return letra;
    }

    void imprimir(char letra, double prom) {

        System.out.println("\nNombre del estudiante: " + nombreAlumno);

        for(int i = 0; i < materias.length; i++) {

            System.out.println("Calificacion " + (i + 1) + ": " + materias[i]);
        }

        System.out.println("Promedio: " + prom);
        System.out.println("Calificacion: " + letra);
    }

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        String nombre;
        double calificaciones[] = new double[5];

        System.out.print("Escribe el nombre del alumno: ");
        nombre = leer.nextLine();

        for(int i = 0; i < calificaciones.length; i++) {

            System.out.print("Escribe la calificacion " + (i + 1) + ": ");
            calificaciones[i] = leer.nextDouble();
        }

        alumno a1 = new alumno(nombre, calificaciones);

        double prom = a1.promedio(calificaciones);

        char letra = a1.calificacionFinal(prom);

        a1.imprimir(letra, prom);

    }
}