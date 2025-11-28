public class CalculadoraPrecios {
    public static double calcularPrecioFinal(double precioBase, String tipoCliente){
        double descuento = obtenerDescuento(tipoCliente);
        double precioConDescuento = precioBase - (precioBase * descuento);
        double precioFinal = precioConDescuento + (precioConDescuento * ConstantesDescuento.IVA);
        return precioFinal;
    }

    private static double obtenerDescuento(String tipoCliente){
        switch (tipoCliente.toLowerCase()){
            case "estudiante":
                return ConstantesDescuento.DESCUENTO_ESTUDIANTE;
            case "adulto mayor":
                return ConstantesDescuento.DESCUENTO_ADULTO_MAYOR;
            case "vip":
                return ConstantesDescuento.DESCUENTO_VIP;
            default:
                return 0;
        }
    }
}
