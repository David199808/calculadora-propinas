public class CalculadoraPropina {

    public static int calcularPropina(int cuenta, int porcentaje){
        return cuenta * porcentaje / 100;
    }

    public static int calcularTotal(int cuenta, int propina) {
        return cuenta + propina;
    }

    public static int calcularPorPersona(int total, int personas) {
        if (personas < 1) {
            throw new IllegalArgumentException("Debe haber al menos 1 persona");
        }
        return (int) (Math.ceil(total / (personas * 100.0)) * 100);
    }

}
