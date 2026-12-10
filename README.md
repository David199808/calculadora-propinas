# Calculadora de propinas

Mini proyecto en Java para practicar métodos, excepciones y pruebas con JUnit 5.

## Qué hace
Recibe el valor de la cuenta, el porcentaje de propina y el número de personas, y calcula:
- La propina
- El total con propina
- Cuánto paga cada persona

## Reglas de negocio
- El pago por persona se **redondea hacia arriba a la centena**, para que nunca falte dinero.
- Debe haber al menos 1 persona. Si no, se lanza `IllegalArgumentException`.

## Tecnologías
- Java 25 (Eclipse Temurin)
- JUnit 5
- IntelliJ IDEA

## Pruebas
6 pruebas unitarias que cubren:
- Propina y total
- División exacta
- Redondeo hacia arriba, incluido un caso que distingue `Math.ceil` de `Math.round`
- Error con 0 personas

## Lo que aprendí
- Con enteros se multiplica antes de dividir, para no perder decimales.
- El resultado esperado de una prueba sale de la regla del negocio, no del código.
- Un buen caso de prueba distingue el código correcto del incorrecto.