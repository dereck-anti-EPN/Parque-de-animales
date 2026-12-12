package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Elefante extends Mamifero implements Caminante, Nadador {
    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Prrruuu!");
    }

    @Override
    public Elefante copia() {
        return copiarEstado(new Elefante(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }

    @Override
    public void nadar() {
        ejecutarActividad("nada", COSTO_NADAR);
    }
}
