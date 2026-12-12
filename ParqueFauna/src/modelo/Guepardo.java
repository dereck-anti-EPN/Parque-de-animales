package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Guepardo extends Mamifero implements Caminante, Corredor {
    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Chirp chirp!");
    }

    @Override
    public Guepardo copia() {
        return copiarEstado(new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }

    @Override
    public void correr() {
        ejecutarActividad("corre", COSTO_CORRER);
    }
}
