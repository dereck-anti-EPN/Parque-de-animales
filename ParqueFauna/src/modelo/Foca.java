package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Foca extends Mamifero implements Nadador, Caminante, Buceador {
    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Arf arf!");
    }

    @Override
    public Foca copia() {
        return copiarEstado(new Foca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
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
