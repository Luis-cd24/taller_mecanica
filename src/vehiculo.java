public class vehiculo {
    //Properties
    private String marca;
    private String modelo;
    private int anio;
    private String color;


    //Constructores
    public vehiculo(String marca, String modelo, int anio, String color){
        this.marca=marca;
        this.modelo=modelo;
        this.color=color;
        this.anio=anio;
    }

    public vehiculo(String marca){
        this.marca=marca;
    }
    //GETTERS AND SETTERS
    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo(){
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getAnio(){
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
    public String getColor(){
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }


}
