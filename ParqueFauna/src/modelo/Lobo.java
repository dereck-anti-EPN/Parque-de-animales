package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;

public class Lobo extends Mamifero implements Caminante, Corredor, Nadador {
    public Lobo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Auuuu!");
    }

    @Override
    public Lobo copia() {
        return copiarEstado(new Lobo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
    }

    @Override
    public void caminar() {
        ejecutarActividad("camina", COSTO_CAMINAR);
    }

    @Override
    public void correr() {
        ejecutarActividad("corre", COSTO_CORRER);
    }

    @Override
    public void nadar() {
        ejecutarActividad("nada", COSTO_NADAR);
    }
}
