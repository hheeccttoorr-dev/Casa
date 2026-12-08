// Clase de prueba
public class Main {
    public static void main(String[] args) {

        // Para crear una habitación primero necesitamos una casa
        Casa casa = new Casa("Calle Mayor 4");
        Casa.Habitacion habitacion = casa.new Habitacion("Salón");
        habitacion.imprimir();

        // La constructora se crea sin necesidad de ninguna casa
        Casa.Constructora constructora = new Casa.Constructora("Obras Sur");
        System.out.println("Constructora: " + constructora.getNombre());

        /*
         Habitacion puede leer direccion aunque sea privada porque está dentro de Casa
         y cada habitación está unida a un objeto Casa.
         Constructora no necesita una casa porque es static: pertenece a la clase Casa,
         no a un objeto concreto
         */
    }
}
