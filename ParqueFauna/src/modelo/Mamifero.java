package modelo;

public abstract class Mamifero extends Animal {
    private String tipoPelaje;

    public Mamifero(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat);
        setTipoPelaje(tipoPelaje);
    }

    public final String getTipoPelaje() {
        return tipoPelaje;
    }

    public final void setTipoPelaje(String tipoPelaje) {
        if (tipoPelaje == null || tipoPelaje.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de pelaje no puede estar vacío.");
        }
        this.tipoPelaje = tipoPelaje.trim();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo de pelaje: " + tipoPelaje);
    }
}
