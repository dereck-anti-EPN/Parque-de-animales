package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Pato extends Ave implements Volador, Nadador, Caminante {
    public Pato(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Cuac cuac!");
    }

    @Override
    public Pato copia() {
        return copiarEstado(new Pato(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas()));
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
