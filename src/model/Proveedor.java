package model;

public class Proveedor extends Persona {
    private String tipoServicio;
    private String nombreEmpresa;

    public Proveedor(String rut, String nombre, String email, Direccion direccion, String tipoServicio, String nombreEmpresa) throws RutInvalidoException {
        super(rut, nombre, email, direccion);
        this.tipoServicio = tipoServicio;
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String nombreEmpresa) { this.nombreEmpresa = nombreEmpresa; }

    @Override
    public String mostrarDatos() {
        return "[PROVEEDOR] " + super.mostrarDatos() + " | Empresa: " + nombreEmpresa + " | Servicio: " + tipoServicio;
    }
}
