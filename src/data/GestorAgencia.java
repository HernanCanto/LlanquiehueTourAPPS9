package data;

import model.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorAgencia {
    private List<Registrable> listaEntidades;
    private Map<String, Persona> mapaPersonasPorRut;

    public GestorAgencia() {
        this.listaEntidades = new ArrayList<>();
        this.mapaPersonasPorRut = new HashMap<>();
    }

    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
        entidad.registrar();

        if (entidad instanceof Persona) {
            Persona p = (Persona) entidad;
            mapaPersonasPorRut.put(p.getRut(), p);
        }
    }

    public void agregarTodas(List<Registrable> entidades) {
        for (Registrable r : entidades) {
            agregarEntidad(r);
        }
    }

    public void mostrarTodasEntidades() {
        System.out.println("
=== LISTADO GENERAL DE ENTIDADES REGISTRADAS ===");
        for (Registrable r : listaEntidades) {
            System.out.println(r.mostrarDatos());
        }
    }

    public Persona buscarPorRut(String rut) {
        return mapaPersonasPorRut.get(rut);
    }

    public void filtrarPorTipoEntidad() {
        System.out.println("
=== CLASIFICACIÓN DE ENTIDADES (USANDO INSTANCEOF) ===");
        int clientes = 0, empleados = 0, proveedores = 0, paquetes = 0;

        for (Registrable r : listaEntidades) {
            if (r instanceof Cliente) {
                clientes++;
            } else if (r instanceof Empleado) {
                empleados++;
            } else if (r instanceof Proveedor) {
                proveedores++;
            } else if (r instanceof PaqueteTuristico) {
                paquetes++;
            }
        }

        System.out.println("Total Clientes: " + clientes);
        System.out.println("Total Empleados: " + empleados);
        System.out.println("Total Proveedores: " + proveedores);
        System.out.println("Total Paquetes Turísticos: " + paquetes);
    }
}
