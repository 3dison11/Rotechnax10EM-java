package rotechnax10em.model;

public class Consumo {

    private int id;
    private String animal;
    private String dispensador;
    private double cantidad;
    private String fecha;

    public Consumo() {}

    public Consumo(int id, String animal, String dispensador, double cantidad, String fecha) {
        this.id = id;
        this.animal = animal;
        this.dispensador = dispensador;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    // Getters y Setters...
}