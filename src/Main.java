public class Main {
    public static void main(String[] args) {
        // Instancia de la clase Vehiculo
        vehiculo vehiculo1 = new vehiculo("Toyota", "Prado", 2026, "Rojo Vino");
        vehiculo vehiculo2 = new vehiculo("BMW");

        // Acceso a los atributos mediante getters
        System.out.println("Marca: " + vehiculo1.getMarca());
        System.out.println("Modelo: " + vehiculo1.getModelo());
        System.out.println("Año: " + vehiculo1.getAnio());
        System.out.println("Color: " + vehiculo1.getColor());

        // Modificación de atributos mediante setters
        vehiculo1.setColor("Azul");
        System.out.println("Nuevo Color: " + vehiculo1.getColor());

        // Imprimir marca del segundo vehículo
        System.out.println("Marca del segundo vehículo: " + vehiculo2.getMarca());
        System.out.println("Modelo del segundo vehículo: " + vehiculo2.getModelo());

        // Agregar modelo al segundo vehículo
        vehiculo2.setModelo("X5");
        System.out.println("Nuevo Modelo del segundo vehículo: " + vehiculo2.getModelo());

        System.out.println("Detalles del Vehículo 1:");
        vehiculo1.printDetails();
        System.out.println("Detalles del Vehículo 2:");
        vehiculo2.printDetails();
    }
}