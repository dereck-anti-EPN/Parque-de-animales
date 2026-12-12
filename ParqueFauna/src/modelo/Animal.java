package modelo;

public abstract class Animal {
    protected static final int COSTO_VOLAR = 15;
    protected static final int COSTO_NADAR = 10;
    protected static final int COSTO_CAMINAR = 5;
    protected static final int COSTO_TREPAR = 12;
    protected static final int COSTO_CORRER = 20;
    protected static final int COSTO_BUCEAR = 18;

    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        this.cantidadAlimentos = 0;
    }

    public final int getId() {
        return id;
    }

    public final void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo.");
        }
        this.id = id;
    }

    public final String getNombre() {
        return nombre;
    }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public final int getEdad() {
        return edad;
    }

    public final void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public final double getPeso() {
        return peso;
    }

    public final void setPeso(double peso) {
        if (!(peso > 0)) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.peso = peso;
    }

    public final int getEnergia() {
        return energia;
    }

    public final void setEnergia(int energia) {
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("La energía debe estar entre 0 y 100.");
        }
        this.energia = energia;
    }

    public final String getHabitat() {
        return habitat;
    }

    public final void setHabitat(String habitat) {
        if (habitat == null || habitat.trim().isEmpty()) {
            throw new IllegalArgumentException("El hábitat no puede estar vacío.");
        }
        this.habitat = habitat.trim();
    }

    public final int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public final void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos < 0) {
            throw new IllegalArgumentException("La cantidad de alimentos no puede ser negativa.");
        }
        this.cantidadAlimentos = cantidadAlimentos;
    }

    public abstract void emitirSonido();

    public abstract String obtenerTipoAnimal();

    public abstract Animal copia();

    public void mostrarInformacion() {
        System.out.println("ID: " + id);
        System.out.println("Especie: " + getClass().getSimpleName());
        System.out.println("Tipo: " + obtenerTipoAnimal());
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Energía: " + energia);
        System.out.println("Hábitat: " + habitat);
        System.out.println("Alimentaciones: " + cantidadAlimentos);
    }

    public void descansar() {
        recuperarEnergia(10);
        System.out.println(nombre + " descansó. Energía: " + energia);
    }

    public void descansar(int minutos) {
        if (minutos <= 0) {
            System.out.println("Los minutos de descanso deben ser mayores que cero.");
            return;
        }
        recuperarEnergia(minutos);
        System.out.println(nombre + " descansó " + minutos + " minutos. Energía: " + energia);
    }

    public void alimentar() {
        recuperarEnergia(20);
        cantidadAlimentos++;
        System.out.println(nombre + " fue alimentado. Energía: " + energia);
    }

    public void alimentar(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad de alimento debe ser mayor que cero.");
            return;
        }
        recuperarEnergia(5L * cantidad);
        cantidadAlimentos++;
        System.out.println(nombre + " fue alimentado con " + cantidad + " unidades. Energía: " + energia);
    }

    protected void ejecutarActividad(String accion, int costo) {
        if (energia < costo) {
            System.out.println("Energía insuficiente: " + nombre + " tiene " + energia
                    + " y necesita " + costo + " para " + accion + ".");
            return;
        }
        energia -= costo;
        System.out.println(nombre + " " + accion + ". Energía restante: " + energia);
    }

    protected final <T extends Animal> T copiarEstado(T destino) {
        destino.setCantidadAlimentos(cantidadAlimentos);
        return destino;
    }

    private void recuperarEnergia(long puntos) {
        energia = (int) Math.min(100L, energia + puntos);
    }
}
