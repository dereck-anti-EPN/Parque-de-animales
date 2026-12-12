package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Cocodrilo extends Reptil implements Nadador, Caminante {
    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Grrrr!");
    }

    @Override
    public Cocodrilo copia() {
        return copiarEstado(new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal()));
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
