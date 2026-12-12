package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Mono extends Mamifero implements Trepador, Caminante {
    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Uuh uuh ah ah!");
    }

    @Override
    public Mono copia() {
        return copiarEstado(new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
    }

    @Override
    public void trepar() {
        ejecutarActividad("trepa", COSTO_TREPAR);
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }
}
