package model;

public class Cliente extends Persona {
    private String tipoMembresia;
    private int toursRealizados;

    public Cliente(String rut, String nombre, String email, Direccion direccion, String tipoMembresia, int toursRealizados) throws RutInvalidoException {
        super(rut, nombre, email, direccion);
        this.tipoMembresia = tipoMembresia;
        this.toursRealizados = toursRealizados;
    }

    public String getTipoMembresia() { return tipoMembresia; }
    public void setTipoMembresia(String tipoMembresia) { this.tipoMembresia = tipoMembresia; }

    public int getToursRealizados() { return toursRealizados; }
    public void setToursRealizados(int toursRealizados) { this.toursRealizados = toursRealizados; }

    @Override
    public String mostrarDatos() {
        return "[CLIENTE] " + super.mostrarDatos() + " | Membresía: " + tipoMembresia + " | Tours: " + toursRealizados;
    }
}
