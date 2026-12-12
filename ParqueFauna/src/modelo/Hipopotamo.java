package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Hipopotamo extends Mamifero implements Nadador, Caminante {
    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Wohh wohh!");
    }

    @Override
    public Hipopotamo copia() {
        return copiarEstado(new Hipopotamo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
    }

    @Override
    public void nadar() {
        ejecutarActividad("nada", COSTO_NADAR);
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }
}
