package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Buho extends Ave implements Volador, Caminante {
    public Buho(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Uuu uuu!");
    }

    @Override
    public Buho copia() {
        return copiarEstado(new Buho(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas()));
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
