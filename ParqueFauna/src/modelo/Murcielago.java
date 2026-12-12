package modelo;

import contratos.Trepador;
import contratos.Volador;

public class Murcielago extends Mamifero implements Volador, Trepador {
    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Chirp chirp!");
    }

    @Override
    public Murcielago copia() {
        return copiarEstado(new Murcielago(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
    }

    @Override
    public void volar() {
        ejecutarActividad("vuela", COSTO_VOLAR);
    }

    @Override
    public void trepar() {
        ejecutarActividad("trepa", COSTO_TREPAR);
    }
}
