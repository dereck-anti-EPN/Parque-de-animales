package modelo;

public abstract class Ave extends Animal {
    private double envergaduraAlas;

    public Ave(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat);
        setEnvergaduraAlas(envergaduraAlas);
    }

    public final double getEnvergaduraAlas() {
        return envergaduraAlas;
    }

    public final void setEnvergaduraAlas(double envergaduraAlas) {
        if (!(envergaduraAlas > 0)) {
            throw new IllegalArgumentException("La envergadura de las alas debe ser mayor que cero.");
        }
        this.envergaduraAlas = envergaduraAlas;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Envergadura de alas: " + envergaduraAlas + " m");
    }
}
