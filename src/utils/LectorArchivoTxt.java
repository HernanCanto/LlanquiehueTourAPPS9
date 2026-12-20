package utils;

import model.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorArchivoTxt {

    public static List<Registrable> cargarEntidades(String rutaArchivo) {
        List<Registrable> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) continue;

                String[] partes = linea.split(";");
                String tipo = partes[0].trim();

                try {
                    if (tipo.equalsIgnoreCase("CLIENTE")) {
                        // CLIENTE;rut;nombre;email;calle;numero;ciudad;membresia;tours
                        Direccion dir = new Direccion(partes[4].trim(), partes[5].trim(), partes[6].trim());
                        Cliente c = new Cliente(partes[1].trim(), partes[2].trim(), partes[3].trim(), dir, partes[7].trim(), Integer.parseInt(partes[8].trim()));
                        lista.add(c);
                    } else if (tipo.equalsIgnoreCase("EMPLEADO")) {
                        // EMPLEADO;rut;nombre;email;calle;numero;ciudad;cargo;sueldo
                        Direccion dir = new Direccion(partes[4].trim(), partes[5].trim(), partes[6].trim());
                        Empleado e = new Empleado(partes[1].trim(), partes[2].trim(), partes[3].trim(), dir, partes[7].trim(), Double.parseDouble(partes[8].trim()));
                        lista.add(e);
                    } else if (tipo.equalsIgnoreCase("PROVEEDOR")) {
                        // PROVEEDOR;rut;nombre;email;calle;numero;ciudad;servicio;empresa
                        Direccion dir = new Direccion(partes[4].trim(), partes[5].trim(), partes[6].trim());
                        Proveedor p = new Proveedor(partes[1].trim(), partes[2].trim(), partes[3].trim(), dir, partes[7].trim(), partes[8].trim());
                        lista.add(p);
                    } else if (tipo.equalsIgnoreCase("PAQUETE")) {
                        // PAQUETE;codigo;nombre;precio;dias
                        PaqueteTuristico pt = new PaqueteTuristico(partes[1].trim(), partes[2].trim(), Double.parseDouble(partes[3].trim()), Integer.parseInt(partes[4].trim()));
                        lista.add(pt);
                    }
                } catch (RutInvalidoException ex) {
                    System.err.println("Error de validación al cargar registro: " + ex.getMessage());
                } catch (Exception ex) {
                    System.err.println("Error al procesar línea: " + linea + " | " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer archivo .txt: " + e.getMessage());
        }
        return lista;
    }
}
