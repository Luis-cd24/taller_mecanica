public class vehiculo {
    //PROPERTIES

    // ENCAPSULATION Private, public, protected(herencias)
    private String marca;
    private String modelo;
    private int anio;
    private String color;

    //CONSTRUCTOR -> Instancia de la clase Vehiculo new Vehiculo(toyota, prado, 2026, rojo vino)
    public vehiculo(String marca, String modelo, int anio, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
    }
    // new Vehiculo("BMW");
    public vehiculo(String marca){
        this.marca= marca;
    }

    //GETTERS AND SETTERS, Publicos para acceder a los atributos privados
    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void printDetails() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Color: " + color);
    }
}