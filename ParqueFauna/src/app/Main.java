package app;

import modelo.Aguila;
import modelo.Animal;
import modelo.Avestruz;
import modelo.Buho;
import modelo.Cisne;
import modelo.Cocodrilo;
import modelo.Delfin;
import modelo.Elefante;
import modelo.Flamenco;
import modelo.Foca;
import modelo.Ganso;
import modelo.Guepardo;
import modelo.Hipopotamo;
import modelo.Iguana;
import modelo.Jaguar;
import modelo.Koala;
import modelo.Lobo;
import modelo.Mono;
import modelo.Murcielago;
import modelo.Nutria;
import modelo.Orca;
import modelo.Pato;
import modelo.Pelicano;
import modelo.Perro;
import modelo.Pinguino;
import modelo.Pulpo;
import modelo.Tiburon;
import modelo.TortugaTerrestre;
import servicios.ParqueFauna;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.Consumer;

public class Main {
    private static final String[] NOMBRES = {
        "Pato", "Águila", "Pingüino", "Tortuga terrestre", "Delfín", "Ganso", "Cisne", "Foca", "Elefante",
        "Murciélago", "Avestruz", "Tiburón", "Cocodrilo", "Hipopótamo", "Flamenco", "Perro", "Orca",
        "Pelícano", "Búho", "Lobo", "Iguana", "Mono", "Jaguar", "Guepardo", "Koala", "Nutria", "Pulpo"
    };
    private static final String GRUPOS = "AAARMAAMMMAPRMAMMAAMRMMMMMI";
    private static final Scanner SC = new Scanner(System.in);
    private static final ParqueFauna PARQUE = new ParqueFauna();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion("Seleccione una opción: ");
            procesar(opcion);
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== PARQUE DE FAUNA =====");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar información de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadísticas");
        System.out.println("0. Salir");
    }

    private static void procesar(int opcion) {
        switch (opcion) {
            case 1:
                registrar();
                break;
            case 2:
                PARQUE.mostrarTodos();
                break;
            case 3:
                buscarPorId();
                break;
            case 4:
                buscarPorNombre();
                break;
            case 5:
                modificar();
                break;
            case 6:
                eliminar();
                break;
            case 7:
                PARQUE.escucharSonidos();
                break;
            case 8:
                PARQUE.clasificarPorTipo();
                break;
            case 9:
                submenuCapacidades();
                break;
            case 10:
                submenuActividades();
                break;
            case 11:
                alimentar();
                break;
            case 12:
                descansar();
                break;
            case 13:
                duplicar();
                break;
            case 14:
                PARQUE.mostrarMultiplesCapacidades();
                break;
            case 15:
                PARQUE.mostrarEstadisticas();
                break;
            case 0:
                System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                break;
            default:
                System.out.println("Opción inválida. Intente nuevamente.");
        }
    }

    private static String leerLinea(String mensaje) {
        System.out.print(mensaje);
        try {
            return SC.nextLine().trim();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Fin de la entrada. Saliendo del sistema.");
            System.exit(0);
            return "";
        }
    }

    private static int leerOpcion(String mensaje) {
        try {
            return Integer.parseInt(leerLinea(mensaje));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerLinea(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerLinea(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    private static void registrar() {
        System.out.println("--- Tipos de animal ---");
        for (int i = 0; i < NOMBRES.length; i++) {
            System.out.println((i + 1) + ". " + NOMBRES[i]);
        }
        int tipo = leerEntero("Tipo de animal (0 para cancelar): ");
        if (tipo == 0) {
            return;
        }
        if (tipo < 1 || tipo > NOMBRES.length) {
            System.out.println("Tipo de animal inválido.");
            return;
        }
        int id = leerEntero("ID: ");
        if (PARQUE.existeId(id)) {
            System.out.println("Registro rechazado: ya existe un animal con el ID " + id + ".");
            return;
        }
        String nombre = leerLinea("Nombre: ");
        int edad = leerEntero("Edad (años): ");
        double peso = leerDecimal("Peso (kg): ");
        int energia = leerEntero("Energía (0-100): ");
        String habitat = leerLinea("Hábitat: ");
        String texto = "";
        double numero = 0;
        switch (GRUPOS.charAt(tipo - 1)) {
            case 'M':
                texto = leerLinea("Tipo de pelaje: ");
                break;
            case 'A':
                numero = leerDecimal("Envergadura de alas (m): ");
                break;
            case 'R':
                numero = leerDecimal("Temperatura corporal (°C): ");
                break;
            case 'P':
                texto = leerLinea("Tipo de agua: ");
                break;
            default:
                numero = leerEntero("Número de extremidades: ");
        }
        try {
            Animal animal = crear(tipo, id, nombre, edad, peso, energia, habitat, texto, numero);
            if (PARQUE.registrar(animal)) {
                System.out.println("Animal registrado exitosamente.");
            } else {
                System.out.println("Registro rechazado.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Registro rechazado: " + e.getMessage());
        }
    }

    private static Animal crear(int tipo, int id, String n, int e, double p, int en, String h, String t, double x) {
        switch (tipo) {
            case 1: return new Pato(id, n, e, p, en, h, x);
            case 2: return new Aguila(id, n, e, p, en, h, x);
            case 3: return new Pinguino(id, n, e, p, en, h, x);
            case 4: return new TortugaTerrestre(id, n, e, p, en, h, x);
            case 5: return new Delfin(id, n, e, p, en, h, t);
            case 6: return new Ganso(id, n, e, p, en, h, x);
            case 7: return new Cisne(id, n, e, p, en, h, x);
            case 8: return new Foca(id, n, e, p, en, h, t);
            case 9: return new Elefante(id, n, e, p, en, h, t);
            case 10: return new Murcielago(id, n, e, p, en, h, t);
            case 11: return new Avestruz(id, n, e, p, en, h, x);
            case 12: return new Tiburon(id, n, e, p, en, h, t);
            case 13: return new Cocodrilo(id, n, e, p, en, h, x);
            case 14: return new Hipopotamo(id, n, e, p, en, h, t);
            case 15: return new Flamenco(id, n, e, p, en, h, x);
            case 16: return new Perro(id, n, e, p, en, h, t);
            case 17: return new Orca(id, n, e, p, en, h, t);
            case 18: return new Pelicano(id, n, e, p, en, h, x);
            case 19: return new Buho(id, n, e, p, en, h, x);
            case 20: return new Lobo(id, n, e, p, en, h, t);
            case 21: return new Iguana(id, n, e, p, en, h, x);
            case 22: return new Mono(id, n, e, p, en, h, t);
            case 23: return new Jaguar(id, n, e, p, en, h, t);
            case 24: return new Guepardo(id, n, e, p, en, h, t);
            case 25: return new Koala(id, n, e, p, en, h, t);
            case 26: return new Nutria(id, n, e, p, en, h, t);
            default: return new Pulpo(id, n, e, p, en, h, (int) x);
        }
    }

    private static void buscarPorId() {
        int id = leerEntero("ID a buscar: ");
        Animal animal = PARQUE.buscarPorId(id);
        if (animal == null) {
            System.out.println("No se encontró ningún animal con el ID " + id + ".");
        } else {
            PARQUE.mostrarResumen(animal);
        }
    }

    private static void buscarPorNombre() {
        String nombre = leerLinea("Nombre a buscar: ");
        ArrayList<Animal> encontrados = PARQUE.buscarPorNombre(nombre);
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron animales con el nombre \"" + nombre + "\".");
            return;
        }
        for (Animal animal : encontrados) {
            System.out.println("------------------------------");
            PARQUE.mostrarResumen(animal);
        }
    }

    private static void modificar() {
        int id = leerEntero("ID del animal a modificar: ");
        Animal animal = PARQUE.buscarPorId(id);
        if (animal == null) {
            System.out.println("No se encontró ningún animal con el ID " + id + ".");
            return;
        }
        System.out.println("Actual: " + animal.getNombre() + " | " + animal.getEdad() + " años | "
                + animal.getPeso() + " kg | energía " + animal.getEnergia() + " | " + animal.getHabitat());
        modificarCampo("nombre", animal::setNombre);
        modificarCampo("edad", v -> animal.setEdad(Integer.parseInt(v)));
        modificarCampo("peso", v -> animal.setPeso(Double.parseDouble(v.replace(',', '.'))));
        modificarCampo("energía", v -> animal.setEnergia(Integer.parseInt(v)));
        modificarCampo("hábitat", animal::setHabitat);
    }

    private static void modificarCampo(String etiqueta, Consumer<String> accion) {
        String valor = leerLinea("Nuevo " + etiqueta + " (Enter para mantener): ");
        if (valor.isEmpty()) {
            return;
        }
        try {
            accion.accept(valor);
            System.out.println("Campo " + etiqueta + " actualizado.");
        } catch (NumberFormatException e) {
            System.out.println("Cambio rechazado: valor numérico inválido.");
        } catch (IllegalArgumentException e) {
            System.out.println("Cambio rechazado: " + e.getMessage());
        }
    }

    private static void eliminar() {
        int id = leerEntero("ID del animal a eliminar: ");
        if (PARQUE.eliminar(id)) {
            System.out.println("Animal eliminado correctamente.");
        } else {
            System.out.println("No se encontró ningún animal con el ID " + id + ".");
        }
    }

    private static void submenuCapacidades() {
        while (true) {
            System.out.println();
            System.out.println("--- Clasificar por capacidad ---");
            System.out.println("1. Voladores");
            System.out.println("2. Nadadores");
            System.out.println("3. Caminantes");
            System.out.println("4. Trepadores");
            System.out.println("5. Corredores");
            System.out.println("6. Buceadores");
            System.out.println("0. Regresar");
            int opcion = leerOpcion("Opción: ");
            if (opcion == 0) {
                return;
            }
            if (opcion >= 1 && opcion <= 6) {
                PARQUE.mostrarCapacidad(opcion);
            } else {
                System.out.println("Opción inválida.");
            }
        }
    }

    private static void submenuActividades() {
        while (true) {
            System.out.println();
            System.out.println("--- Ejecutar actividad ---");
            System.out.println("1. Volar");
            System.out.println("2. Nadar");
            System.out.println("3. Caminar");
            System.out.println("4. Trepar");
            System.out.println("5. Correr");
            System.out.println("6. Bucear");
            System.out.println("0. Regresar");
            int opcion = leerOpcion("Opción: ");
            if (opcion == 0) {
                return;
            }
            if (opcion >= 1 && opcion <= 6) {
                int id = leerEntero("ID del animal: ");
                PARQUE.ejecutarActividad(id, opcion);
            } else {
                System.out.println("Opción inválida.");
            }
        }
    }

    private static void alimentar() {
        int id = leerEntero("ID del animal: ");
        int cantidad = leerEntero("Cantidad de alimentos (0 = alimentación simple): ");
        PARQUE.alimentar(id, cantidad);
    }

    private static void descansar() {
        int id = leerEntero("ID del animal: ");
        int minutos = leerEntero("Minutos de descanso (0 = descanso simple): ");
        PARQUE.descansar(id, minutos);
    }

    private static void duplicar() {
        int id = leerEntero("ID del animal a duplicar: ");
        Animal copia = PARQUE.duplicar(id);
        if (copia == null) {
            System.out.println("No se encontró ningún animal con el ID " + id + ".");
        } else {
            System.out.println("Animal duplicado. La copia recibió el ID " + copia.getId() + ".");
        }
    }
}
