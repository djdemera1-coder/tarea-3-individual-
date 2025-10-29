
/**
 * Clase que representa una motocicleta.
 */
public class Motocicleta extends Vehiculo {

    private int cilindrada;

    /**
     * Constructor de la clase Motocicleta.
     * @param marca Marca.
     * @param modelo Modelo.
     * @param anio Año.
     * @param precio Precio.
     * @param cilindrada Cilindrada en cc.
     * @throws ValidacionException Si el año es inválido.
     */
    public Motocicleta(String marca, String modelo, int anio, double precio, int cilindrada)
            throws ValidacionException {
        super(marca, modelo, anio, precio);
        this.cilindrada = cilindrada;
    }

    /**
     * Obtiene la cilindrada.
     * @return Cilindrada.
     */
    public int getCilindrada() {
        return cilindrada;
    }

    /**
     * Establece la cilindrada.
     * @param cilindrada Cilindrada.
     */
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public String mostrarInfo() {
        return "Motocicleta - Marca: " + getMarca() + ", Modelo: " + getModelo() +
               ", Año: " + getAnio() + ", Precio: $" + getPrecio() +
               ", Cilindrada: " + cilindrada + "cc, ID: " + generarIDInterno();
    }
}
