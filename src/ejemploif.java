public class ejemploif {
    public static void main(String[] args) {
        int rango= 90;

        if (rango>=0 && rango<=30){
            System.out.println("Rango muy Bajo");
        }
        if (rango>=21 && rango<=50){
            System.out.println("Rango Bajo");
        }
        if (rango>=51 && rango<=80){
            System.out.println("Rango medio");
        }

        if (rango>=81 && rango<=100){
            System.out.println("alto");
        }

        if (rango>100){
            System.out.println("fuera de rango");
        }

    }
}
