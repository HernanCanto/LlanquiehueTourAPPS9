package app;

import data.GestorAgencia;
import model.*;
import utils.LectorArchivoTxt;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   LLANQUIHUE TOUR - SISTEMA INTEGRAL (EFT S9)   ");
        System.out.println("=================================================");

        GestorAgencia gestor = new GestorAgencia();

        // 1. Carga masiva de datos desde archivo .txt
        System.out.println(" 1. CARGANDO DATOS DESDE ARCHIVO 'datos_agencia.txt'...");
        List<Registrable> datosArchivo = LectorArchivoTxt.cargarEntidades("datos_agencia.txt");
        gestor.agregarTodas(datosArchivo);

        // 2. Demostración de validación try-catch con Excepción personalizada
        System.out.println(" 2. PRUEBA DE VALIDACIÓN CON EXCEPCIÓN PERSONALIZADA (try-catch)...");
        try {
            Direccion dirInvalida = new Direccion("Av. Errázuriz", "50", "Pucón");
            System.out.println("Intentando crear cliente con RUT inválido...");
            Cliente clienteError = new Cliente("123", "Juan Pérez", "juan@mail.com", dirInvalida, "Estándar", 1);
        } catch (RutInvalidoException e) {
            System.out.println("-> EXCEPCIÓN CAPTURADA EXITOSAMENTE: " + e.getMessage());
        }

        // 3. Listado General
        gestor.mostrarTodasEntidades();

        // 4. Filtrado y conteo con instanceof
        gestor.filtrarPorTipoEntidad();

        // 5. Búsqueda rápida mediante HashMap por RUT
        System.out.println(" === BÚSQUEDA RÁPIDA POR RUT EN HASHMAP ===");
        String rutBusqueda = "18.765.432-1";
        Persona encontrada = gestor.buscarPorRut(rutBusqueda);
        if (encontrada != null) {
            System.out.println("Persona Encontrada: " + encontrada.mostrarDatos());
        } else {
            System.out.println("No se encontró registro para el RUT " + rutBusqueda);
        }

        System.out.println(" =================================================");
        System.out.println("   PROTOTIPO EFT EJECUTADO CON ÉXITO            ");
        System.out.println("=================================================");
    }
}
