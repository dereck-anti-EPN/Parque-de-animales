package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Orca extends Mamifero implements Nadador, Buceador {
    public Orca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Eeee clic!");
    }

    @Override
    public Orca copia() {
        return copiarEstado(new Orca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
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
