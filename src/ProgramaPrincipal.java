import java.util.Scanner;

public class ProgramaPrincipal {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("  CALCULADORA DE PRECIOS  ");
        System.out.println("Pon el precio base: ");
        double precioBase = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Tipo de cliente: ");
        String tipoCliente = scanner.nextLine();

        double precioFinal = CalculadoraPrecios.calcularPrecioFinal(precioBase, tipoCliente);

        System.out.println("\nPrecio final con el descuento y el IVA aplicados: " + precioFinal + " €");
    }
}