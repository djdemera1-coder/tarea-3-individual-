

/**
 * Clase que representa un automóvil.
 * Hereda de Vehiculo e incluye atributos específicos.
 */
public class Automovil extends Vehiculo {

    private int puertas;

    /**
     * Constructor de la clase Automovil.
     * @param marca Marca.
     * @param modelo Modelo.
     * @param anio Año de fabricación.
     * @param precio Precio.
     * @param puertas Número de puertas.
     * @throws ValidacionException Si el año es inválido.
     */
    public Automovil(String marca, String modelo, int anio, double precio, int puertas)
            throws ValidacionException {
        super(marca, modelo, anio, precio);
        this.puertas = puertas;
    }

    /**
     * Obtiene el número de puertas.
     * @return Puertas.
     */
    public int getPuertas() {
        return puertas;
    }

    /**
     * Establece el número de puertas.
     * @param puertas Número de puertas.
     */
    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    @Override
    public String mostrarInfo() {
        return "Automóvil - Marca: " + getMarca() + ", Modelo: " + getModelo() +
               ", Año: " + getAnio() + ", Precio: $" + getPrecio() +
               ", Puertas: " + puertas + ", ID: " + generarIDInterno();
    }
}
