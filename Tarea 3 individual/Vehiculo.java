

/**
 * Clase abstracta que representa un Vehículo genérico.
 * Proporciona atributos y comportamientos comunes a todos los vehículos.
 */
public abstract class Vehiculo {

    private static int contadorVehiculos = 0;

    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    /**
     * Constructor de la clase Vehiculo.
     * @param marca Marca del vehículo.
     * @param modelo Modelo del vehículo.
     * @param anio Año de fabricación.
     * @param precio Precio del vehículo.
     * @throws ValidacionException Si el año es inválido.
     */
    public Vehiculo(String marca, String modelo, int anio, double precio) throws ValidacionException {
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
        setPrecio(precio);
        contadorVehiculos++;
    }

    public String getMarca() {
        return marca;
    }

    /**
     * Establece la marca del vehículo.
     * @param marca Marca a asignar.
     * @throws IllegalArgumentException Si la marca está vacía o es nula.
     */
    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    /**
     * Establece el año del vehículo, validando que sea mayor a 1900.
     * @param anio Año de fabricación.
     * @throws ValidacionException Si el año es menor o igual a 1900.
     */
    public void setAnio(int anio) throws ValidacionException {
        if (anio < 1900) {
            throw new ValidacionException("El año debe ser mayor a 1900");
        }
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Genera un identificador interno para el vehículo.
     * Solo visible para clases hijas.
     * @return Identificador único.
     */
    protected String generarIDInterno() {
        return "VH-" + contadorVehiculos + "-" + modelo.toUpperCase();
    }

    /**
     * Devuelve el número total de vehículos creados.
     * @return Contador de vehículos.
     */
    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }

    /**
     * Método abstracto que debe implementarse en clases hijas.
     * @return Información del vehículo.
     */
    public abstract String mostrarInfo();
}
