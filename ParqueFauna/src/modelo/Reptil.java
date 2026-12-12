package modelo;

public abstract class Reptil extends Animal {
    private double temperaturaCorporal;

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat);
        setTemperaturaCorporal(temperaturaCorporal);
    }

    public final double getTemperaturaCorporal() {
        return temperaturaCorporal;
    }

    public final void setTemperaturaCorporal(double temperaturaCorporal) {
        if (!(temperaturaCorporal >= 0 && temperaturaCorporal <= 60)) {
            throw new IllegalArgumentException("La temperatura corporal debe estar entre 0 y 60 °C.");
        }
        this.temperaturaCorporal = temperaturaCorporal;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Temperatura corporal: " + temperaturaCorporal + " °C");
    }
}
