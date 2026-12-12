package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Trepador;

public class Iguana extends Reptil implements Caminante, Trepador, Nadador {
    public Iguana(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Ssst!");
    }

    @Override
    public Iguana copia() {
        return copiarEstado(new Iguana(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal()));
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }

    @Override
    public void trepar() {
        ejecutarActividad("trepa", COSTO_TREPAR);
    }

    @Override
    public void nadar() {
        ejecutarActividad("nada", COSTO_NADAR);
    }
}
