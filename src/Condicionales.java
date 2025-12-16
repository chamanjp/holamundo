public class Condicionales {
    public static void main(String[] args) {
    int edad =29;
  if (edad>=18 && edad<=30){
      System.out.println("Edad dentrol del rango permitido");
  }
  // validar si cun cliente califica a un prestamo
         double ingresos = 3200 ;
  boolean tienedeuda = false;
  int aniostrabajo = 2;
  int age=21 ;
  boolean califica=true;

  if (ingresos <=2500){
      califica = false;
   }
  if (tienedeuda == true) {
      califica = false;
  }
  if (aniostrabajo < 2 ) {
      califica = false;
  }

   if (age < 21 || age > 65){
            califica = false;
   }

   if (califica) {
       System.out.println("Cliente APTO para el prestamo");
   }
   if (!califica) {
      System.out.println("Cliente NO APTO para el prestamo");
    }

    }
}
