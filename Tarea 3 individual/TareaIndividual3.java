
import java.util.InputMismatchException;
import java.util.Scanner;


/**
 * Clase principal del programa.
 * Demuestra el uso del sistema con manejo de excepciones.
 */
public class TareaIndividual3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean exito = false;

        System.out.println("=== SISTEMA DE CONCESIONARIA ===");

        while (!exito) {
            try {
                System.out.print("Ingrese marca del vehículo: ");
                String marca = sc.nextLine();

                System.out.print("Ingrese modelo: ");
                String modelo = sc.nextLine();

                System.out.print("Ingrese año: ");
                int anio = sc.nextInt();

                System.out.print("Ingrese precio: ");
                double precio = sc.nextDouble();

                System.out.print("Ingrese número de puertas: ");
                int puertas = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                Automovil auto = new Automovil(marca, modelo, anio, precio, puertas);
                System.out.println("\nVehículo creado con éxito:");
                System.out.println(auto.mostrarInfo());

                System.out.println("\nTotal de vehículos registrados: " + Vehiculo.getContadorVehiculos());
                exito = true;

            } catch (ValidacionException e) {
                System.out.println("Error de validación: " + e.getMessage());
                sc.nextLine(); // limpiar buffer
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar el tipo de dato correcto.");
                sc.nextLine(); // limpiar buffer
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                sc.nextLine();
            } finally {
                System.out.println("Operación finalizada.\n");
            }
        }

        sc.close();
    }
}
