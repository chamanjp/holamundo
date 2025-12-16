import java.util.Scanner;

public class BuvleDowhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=  1;
        String clavecorrecta="java123";
        String clave;
        int intentos=3 ;

        do  {
            System.out.println("Ingresa Clave :");
            clave = sc.nextLine();
            if (clavecorrecta.equals(clave)) {
                System.out.println("clave correcta");
                intentos=0;
            } else {
               intentos= intentos-1;
               if (intentos==0){
                   System.out.println("Muchos intentos");
               }
            }
        } while (intentos !=0);
    }
}
