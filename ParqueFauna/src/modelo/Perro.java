package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;

public class Perro extends Mamifero implements Nadador, Caminante, Corredor {
    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: ¡Guau guau!");
    }

    @Override
    public Perro copia() {
        return copiarEstado(new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje()));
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
    public void correr() {
        ejecutarActividad("corre", COSTO_CORRER);
    }
}
