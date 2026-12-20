package model;

public abstract class Persona implements Registrable {
    private String rut;
    private String nombre;
    private String email;
    private Direccion direccion; // Composición

    public Persona(String rut, String nombre, String email, Direccion direccion) throws RutInvalidoException {
        setRut(rut);
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public String getRut() { return rut; }
    
    public void setRut(String rut) throws RutInvalidoException {
        if (rut == null || rut.trim().length() < 7) {
            throw new RutInvalidoException("El RUT ingresado ('" + rut + "') no es válido.");
        }
        this.rut = rut;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    @Override
    public void registrar() {
        System.out.println("[REGISTRO] Entidad Persona registrada: " + nombre + " (" + rut + ")");
    }

    @Override
    public String mostrarDatos() {
        return "RUT: " + rut + " | Nombre: " + nombre + " | Email: " + email + " | Dirección: [" + direccion + "]";
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
