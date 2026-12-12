package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {
    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, int numeroExtremidades) {
        super(id, nombre, edad, peso, energia, habitat, numeroExtremidades);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " no emite sonidos audibles.");
    }

    @Override
    public Pulpo copia() {
        return copiarEstado(new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getNumeroExtremidades()));
    }

    @Override
    public void nadar() {
        ejecutarActividad("nada", COSTO_NADAR);
    }

    @Override
    public void bucear() {
        ejecutarActividad("bucea", COSTO_BUCEAR);
    }
}
