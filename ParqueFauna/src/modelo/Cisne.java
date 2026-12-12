package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Cisne extends Ave implements Volador, Nadador, Caminante {
    public Cisne(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Pooo pooo!");
    }

    @Override
    public Cisne copia() {
        return copiarEstado(new Cisne(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas()));
    }

    @Override
    public void volar() {
        ejecutarActividad("vuela", COSTO_VOLAR);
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
