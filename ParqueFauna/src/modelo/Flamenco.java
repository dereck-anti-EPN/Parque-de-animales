package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Flamenco extends Ave implements Volador, Caminante {
    public Flamenco(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Honk honk!");
    }

    @Override
    public Flamenco copia() {
        return copiarEstado(new Flamenco(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas()));
    }

    @Override
    public void volar() {
        ejecutarActividad("vuela", COSTO_VOLAR);
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }
}
