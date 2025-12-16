import java.util.Scanner;
public class input {

    public static void main(String[] args) {
         Scanner scan= new Scanner(System.in);
        System.out.println("Ingrese Nombre" );
        String nombre = scan.nextLine();
        System.out.println("Ingrese Primera Nota" );
        int n1=0;
        int n2=0;
        int n3=0;

        n1 = scan.nextInt();
        System.out.println("Ingrese Segunda Nota" );
        n2 = scan.nextInt();
        System.out.println("Ingrese Trabajo Final" );
        n3 = scan.nextInt();

        System.out.println("Ingrese Edad" );
        int edad = scan.nextInt();
        System.out.println("Hola "+ nombre +" tienes "+ edad );

        double promedio =( n1 * 0.30)+( n1 * 0.30)+( n1 * 0.40);

        System.out.println("--------------------------------" );
        System.out.println("REPORTE ACADEMICO" );
        System.out.println("--------------------------------" );
        System.out.println("Nombre  "+ nombre );
        System.out.println("Edad  "+ edad );
        System.out.println("Promedio Final  "+ promedio);
        if (edad < 18) {
            System.out.println("Alumno menor de edad, se recomienda\n" +
                    "acompañamiento");
        }
        if (promedio > 10) {
            System.out.println("¡Felicitaciones!");
        } else {
            System.out.println("Debe reforzar sus estudios");
        }
        if ( promedio >= 10.00 && promedio < 11 ) {
            System.out.println("El alumno está a 1 punto o menos de aprobar");
        }
    }

}
