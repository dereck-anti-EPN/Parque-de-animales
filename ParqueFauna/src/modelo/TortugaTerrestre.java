package modelo;

import contratos.Caminante;

public class TortugaTerrestre extends Reptil implements Caminante {
    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: Ssss...");
    }

    @Override
    public TortugaTerrestre copia() {
        return copiarEstado(new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal()));
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }
}
