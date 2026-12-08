public class Casa {

    private String direccion;

    public Casa(String direccion) {
        this.direccion = direccion;
    }

    // Clase interna NO estática: cada habitación pertenece a una casa concreta
    public class Habitacion {

        private String nombre;

        public Habitacion(String nombre) {
            this.nombre = nombre;
        }

        // Muestra la habitación y la dirección de su casa
        public void imprimir() {
            System.out.println("Habitación: " + nombre + ", dirección: " + direccion);
        }
    }

    // Clase anidada estática: no depende de ninguna casa
    public static class Constructora {

        private String nombre;

        public Constructora(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }
    }
}
