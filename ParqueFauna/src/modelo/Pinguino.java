package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador {
    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Ec ec ec!");
    }

    @Override
    public Pinguino copia() {
        return copiarEstado(new Pinguino(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas()));
    }

    @Override
    public void nadar() {
        ejecutarActividad("nada", COSTO_NADAR);
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }

    @Override
    public void bucear() {
        ejecutarActividad("bucea", COSTO_BUCEAR);
    }
}
