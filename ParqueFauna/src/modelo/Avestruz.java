package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Avestruz extends Ave implements Caminante, Corredor {
    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Bum bum!");
    }

    @Override
    public Avestruz copia() {
        return copiarEstado(new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas()));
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
