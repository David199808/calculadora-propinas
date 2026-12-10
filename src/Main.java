//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    final int CUENTA = 100000;
    final int PORCENTAJE = 10;
    final int PERSONAS = 3;

    int propina = CalculadoraPropina.calcularPropina(CUENTA, PORCENTAJE);
    int total = CalculadoraPropina.calcularTotal(CUENTA, propina);
    int pagoPorPersona = CalculadoraPropina.calcularPorPersona(total, PERSONAS);

    IO.println("Cuenta: " + CUENTA);
    IO.println("Propina (" + PORCENTAJE +"%): " + propina);
    IO.println("Total: " + total);
    IO.println("Cada Persona (" + PERSONAS + ") Paga: " + pagoPorPersona);
}
