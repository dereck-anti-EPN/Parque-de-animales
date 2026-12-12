package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;

public class Jaguar extends Mamifero implements Caminante, Corredor, Trepador, Nadador {
    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Roarrr!");
    }

    @Override
    public Jaguar copia() {
        return copiarEstado(new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }

    @Override
    public void correr() {
        ejecutarActividad("corre", COSTO_CORRER);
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
