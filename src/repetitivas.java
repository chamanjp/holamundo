public class repetitivas {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        int  [] numeros= {4,8,12,3} ;
        int suma = 0 ;
        for (int j=0; j< numeros.length; j++){
            suma = suma + numeros[j];
        }
        System.out.println(suma);





   int[] valores = {15, 8, 40,22,9};
    int mayor = valores[0];
 for (int c = 1; c < valores.length; c++) {
        if (valores[c] > mayor) {
            mayor = valores[c];
        }
    }
System.out.println("El número mayor es: " + mayor);
    }
}
