package modelo;

public abstract class Invertebrado extends Animal {
    private int numeroExtremidades;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int numeroExtremidades) {
        super(id, nombre, edad, peso, energia, habitat);
        setNumeroExtremidades(numeroExtremidades);
    }

    public final int getNumeroExtremidades() {
        return numeroExtremidades;
    }

    public final void setNumeroExtremidades(int numeroExtremidades) {
        if (numeroExtremidades < 0) {
            throw new IllegalArgumentException("El número de extremidades no puede ser negativo.");
        }
        this.numeroExtremidades = numeroExtremidades;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Invertebrado";
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Número de extremidades: " + numeroExtremidades);
    }
}
