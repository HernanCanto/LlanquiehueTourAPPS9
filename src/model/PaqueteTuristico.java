package model;

public class PaqueteTuristico implements Registrable {
    private String codigo;
    private String nombreTour;
    private double precio;
    private int duracionDias;

    public PaqueteTuristico(String codigo, String nombreTour, double precio, int duracionDias) {
        this.codigo = codigo;
        this.nombreTour = nombreTour;
        this.precio = precio;
        this.duracionDias = duracionDias;
    }

    public String getCodigo() { return codigo; }
    public String getNombreTour() { return nombreTour; }
    public double getPrecio() { return precio; }
    public int getDuracionDias() { return duracionDias; }

    @Override
    public void registrar() {
        System.out.println("[REGISTRO] Paquete Turístico registrado: " + nombreTour + " (" + codigo + ")");
    }

    @Override
    public String mostrarDatos() {
        return "[PAQUETE TURÍSTICO] Código: " + codigo + " | Tour: " + nombreTour + " | Duración: " + duracionDias + " día(s) | Precio: $" + precio;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
