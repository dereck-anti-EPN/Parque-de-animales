package servicios;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import modelo.Animal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ParqueFauna {
    private final ArrayList<Animal> animales = new ArrayList<>();
    private final HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private final ArrayList<Volador> voladores = new ArrayList<>();
    private final ArrayList<Nadador> nadadores = new ArrayList<>();
    private final ArrayList<Caminante> caminantes = new ArrayList<>();
    private final ArrayList<Trepador> trepadores = new ArrayList<>();
    private final ArrayList<Corredor> corredores = new ArrayList<>();
    private final ArrayList<Buceador> buceadores = new ArrayList<>();

    public int totalAnimales() {
        return animales.size();
    }

    public boolean existeId(int id) {
        return animalesPorId.containsKey(id);
    }

    public boolean registrar(Animal animal) {
        if (animal == null || animalesPorId.containsKey(animal.getId())) {
            return false;
        }
        animales.add(animal);
        animalesPorId.put(animal.getId(), animal);
        clasificar(animal);
        return true;
    }

    private void clasificar(Animal animal) {
        if (animal instanceof Volador) {
            voladores.add((Volador) animal);
        }
        if (animal instanceof Nadador) {
            nadadores.add((Nadador) animal);
        }
        if (animal instanceof Caminante) {
            caminantes.add((Caminante) animal);
        }
        if (animal instanceof Trepador) {
            trepadores.add((Trepador) animal);
        }
        if (animal instanceof Corredor) {
            corredores.add((Corredor) animal);
        }
        if (animal instanceof Buceador) {
            buceadores.add((Buceador) animal);
        }
    }

    public boolean eliminar(int id) {
        Animal animal = animalesPorId.remove(id);
        if (animal == null) {
            return false;
        }
        animales.remove(animal);
        if (animal instanceof Volador) {
            voladores.remove((Volador) animal);
        }
        if (animal instanceof Nadador) {
            nadadores.remove((Nadador) animal);
        }
        if (animal instanceof Caminante) {
            caminantes.remove((Caminante) animal);
        }
        if (animal instanceof Trepador) {
            trepadores.remove((Trepador) animal);
        }
        if (animal instanceof Corredor) {
            corredores.remove((Corredor) animal);
        }
        if (animal instanceof Buceador) {
            buceadores.remove((Buceador) animal);
        }
        return true;
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public ArrayList<Animal> buscarPorNombre(String nombre) {
        ArrayList<Animal> resultado = new ArrayList<>();
        if (nombre == null) {
            return resultado;
        }
        String buscado = nombre.trim().toLowerCase();
        for (Animal animal : animales) {
            if (animal.getNombre().toLowerCase().contains(buscado)) {
                resultado.add(animal);
            }
        }
        return resultado;
    }

    public Animal duplicar(int id) {
        Animal original = animalesPorId.get(id);
        if (original == null) {
            return null;
        }
        Animal copia = original.copia();
        copia.setId(Collections.max(animalesPorId.keySet()) + 1);
        registrar(copia);
        return copia;
    }

    public ArrayList<String> obtenerCapacidades(Animal animal) {
        ArrayList<String> capacidades = new ArrayList<>();
        if (animal instanceof Volador) {
            capacidades.add("Volador");
        }
        if (animal instanceof Nadador) {
            capacidades.add("Nadador");
        }
        if (animal instanceof Caminante) {
            capacidades.add("Caminante");
        }
        if (animal instanceof Trepador) {
            capacidades.add("Trepador");
        }
        if (animal instanceof Corredor) {
            capacidades.add("Corredor");
        }
        if (animal instanceof Buceador) {
            capacidades.add("Buceador");
        }
        return capacidades;
    }

    public int contarCapacidades(Animal animal) {
        return obtenerCapacidades(animal).size();
    }

    public void mostrarResumen(Animal animal) {
        animal.mostrarInformacion();
        System.out.println("Capacidades: " + String.join(", ", obtenerCapacidades(animal)));
    }

    public void mostrarTodos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal animal : animales) {
            System.out.println("------------------------------");
            mostrarResumen(animal);
        }
        System.out.println("------------------------------");
    }

    public void escucharSonidos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal animal : animales) {
            animal.emitirSonido();
        }
    }

    public void clasificarPorTipo() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        Map<String, ArrayList<Animal>> grupos = new LinkedHashMap<>();
        for (Animal animal : animales) {
            grupos.computeIfAbsent(animal.obtenerTipoAnimal(), k -> new ArrayList<>()).add(animal);
        }
        for (Map.Entry<String, ArrayList<Animal>> entrada : grupos.entrySet()) {
            System.out.println("--- " + entrada.getKey() + " (" + entrada.getValue().size() + ") ---");
            for (Animal animal : entrada.getValue()) {
                System.out.println("[" + animal.getId() + "] " + animal.getNombre()
                        + " (" + animal.getClass().getSimpleName() + ")");
            }
        }
    }

    public void mostrarCapacidad(int opcion) {
        switch (opcion) {
            case 1:
                listarCapacidad("Voladores", voladores);
                break;
            case 2:
                listarCapacidad("Nadadores", nadadores);
                break;
            case 3:
                listarCapacidad("Caminantes", caminantes);
                break;
            case 4:
                listarCapacidad("Trepadores", trepadores);
                break;
            case 5:
                listarCapacidad("Corredores", corredores);
                break;
            case 6:
                listarCapacidad("Buceadores", buceadores);
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private void listarCapacidad(String titulo, List<?> lista) {
        System.out.println("--- " + titulo + " (" + lista.size() + ") ---");
        if (lista.isEmpty()) {
            System.out.println("No hay animales con esta capacidad.");
            return;
        }
        for (Object objeto : lista) {
            if (objeto instanceof Animal) {
                Animal animal = (Animal) objeto;
                System.out.println("[" + animal.getId() + "] " + animal.getNombre()
                        + " - " + animal.getClass().getSimpleName()
                        + " (Energía: " + animal.getEnergia() + ")");
            }
        }
    }

    public void ejecutarActividad(int id, int actividad) {
        Animal animal = animalesPorId.get(id);
        if (animal == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
            return;
        }
        boolean soportada;
        String nombreActividad;
        switch (actividad) {
            case 1:
                nombreActividad = "volar";
                soportada = animal instanceof Volador;
                if (soportada) {
                    ((Volador) animal).volar();
                }
                break;
            case 2:
                nombreActividad = "nadar";
                soportada = animal instanceof Nadador;
                if (soportada) {
                    ((Nadador) animal).nadar();
                }
                break;
            case 3:
                nombreActividad = "caminar";
                soportada = animal instanceof Caminante;
                if (soportada) {
                    ((Caminante) animal).caminar();
                }
                break;
            case 4:
                nombreActividad = "trepar";
                soportada = animal instanceof Trepador;
                if (soportada) {
                    ((Trepador) animal).trepar();
                }
                break;
            case 5:
                nombreActividad = "correr";
                soportada = animal instanceof Corredor;
                if (soportada) {
                    ((Corredor) animal).correr();
                }
                break;
            case 6:
                nombreActividad = "bucear";
                soportada = animal instanceof Buceador;
                if (soportada) {
                    ((Buceador) animal).bucear();
                }
                break;
            default:
                System.out.println("Actividad inválida.");
                return;
        }
        if (!soportada) {
            System.out.println("Capacidad no soportada: " + animal.getNombre() + " ("
                    + animal.getClass().getSimpleName() + ") no puede " + nombreActividad + ".");
        }
    }

    public void alimentar(int id, int cantidad) {
        Animal animal = animalesPorId.get(id);
        if (animal == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
            return;
        }
        if (cantidad == 0) {
            animal.alimentar();
        } else {
            animal.alimentar(cantidad);
        }
    }

    public void descansar(int id, int minutos) {
        Animal animal = animalesPorId.get(id);
        if (animal == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
            return;
        }
        if (minutos == 0) {
            animal.descansar();
        } else {
            animal.descansar(minutos);
        }
    }

    public void mostrarMultiplesCapacidades() {
        int mostrados = 0;
        for (Animal animal : animales) {
            ArrayList<String> capacidades = obtenerCapacidades(animal);
            if (capacidades.size() >= 2) {
                mostrados++;
                System.out.println("[" + animal.getId() + "] " + animal.getNombre() + " ("
                        + animal.getClass().getSimpleName() + ") - " + capacidades.size()
                        + " capacidades: " + String.join(", ", capacidades));
            }
        }
        if (mostrados == 0) {
            System.out.println("No hay animales con varias capacidades.");
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("========== ESTADÍSTICAS ==========");
        System.out.println("Total de animales: " + animales.size());

        Map<String, Integer> porTipo = new LinkedHashMap<>();
        int unaCapacidad = 0;
        int dosCapacidades = 0;
        int tresOMas = 0;
        int sinEnergia = 0;
        int totalAlimentaciones = 0;
        double sumaEdad = 0;
        double sumaPeso = 0;
        double sumaEnergia = 0;
        Animal mayorPeso = null;
        Animal mayorEdad = null;
        ArrayList<String> energiaBaja = new ArrayList<>();

        for (Animal animal : animales) {
            porTipo.merge(animal.obtenerTipoAnimal(), 1, Integer::sum);
            int capacidades = contarCapacidades(animal);
            if (capacidades == 1) {
                unaCapacidad++;
            } else if (capacidades == 2) {
                dosCapacidades++;
            } else if (capacidades >= 3) {
                tresOMas++;
            } else {
                sinEnergia++;
            }
            sumaEdad += animal.getEdad();
            sumaPeso += animal.getPeso();
            sumaEnergia += animal.getEnergia();
            totalAlimentaciones += animal.getCantidadAlimentos();
            if (mayorPeso == null || animal.getPeso() > mayorPeso.getPeso()) {
                mayorPeso = animal;
            }
            if (mayorEdad == null || animal.getEdad() > mayorEdad.getEdad()) {
                mayorEdad = animal;
            }
            if (animal.getEnergia() < 20) {
                energiaBaja.add(animal.getNombre() + " (" + animal.getEnergia() + ")");
            }
        }

        System.out.println("Animales por tipo:");
        if (porTipo.isEmpty()) {
            System.out.println("  Ninguno");
        }
        for (Map.Entry<String, Integer> entrada : porTipo.entrySet()) {
            System.out.println("  " + entrada.getKey() + ": " + entrada.getValue());
        }

        System.out.println("Animales por capacidad:");
        System.out.println("  Voladores: " + voladores.size());
        System.out.println("  Nadadores: " + nadadores.size());
        System.out.println("  Caminantes: " + caminantes.size());
        System.out.println("  Trepadores: " + trepadores.size());
        System.out.println("  Corredores: " + corredores.size());
        System.out.println("  Buceadores: " + buceadores.size());

        System.out.println("Animales según su número de capacidades:");
        System.out.println("  Con una capacidad: " + unaCapacidad);
        System.out.println("  Con dos capacidades: " + dosCapacidades);
        System.out.println("  Con tres o más capacidades: " + tresOMas);
        if (sinEnergia > 0) {
            System.out.println("  Sin capacidades: " + sinEnergia);
        }

        if (animales.isEmpty()) {
            System.out.println("Promedio de edad: N/A");
            System.out.println("Promedio de peso: N/A");
            System.out.println("Promedio de energía: N/A");
            System.out.println("Animal de mayor peso: N/A");
            System.out.println("Animal de mayor edad: N/A");
        } else {
            int total = animales.size();
            System.out.println(String.format("Promedio de edad: %.2f años", sumaEdad / total));
            System.out.println(String.format("Promedio de peso: %.2f kg", sumaPeso / total));
            System.out.println(String.format("Promedio de energía: %.2f", sumaEnergia / total));
            System.out.println("Animal de mayor peso: " + mayorPeso.getNombre() + " (" + mayorPeso.getPeso() + " kg)");
            System.out.println("Animal de mayor edad: " + mayorEdad.getNombre() + " (" + mayorEdad.getEdad() + " años)");
        }

        System.out.println("Animales con energía inferior a 20: " + energiaBaja.size()
                + (energiaBaja.isEmpty() ? "" : " -> " + String.join(", ", energiaBaja)));
        System.out.println("Total de alimentaciones: " + totalAlimentaciones);
        System.out.println("==================================");
    }
}
