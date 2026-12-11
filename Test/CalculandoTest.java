import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculandoTest {

    /**
     * Juan Manuel Romero Redondo
     */
    @Test
    void testAdd() {
        //Caso base y prueba unitaria
        System.out.println("add");
        double number1 = 0.0;
        double number2 = 0.0;
        Calculando instance = new Calculando();
        double expResult = 0.0;
        double result = instance.add(number1, number2);
        assertEquals(expResult, result, 0.0);

        // Pruebas con positivos
        assertEquals(5.0, instance.add(2.0, 3.0), 0.0);
        assertEquals(15.0, instance.add(10.0, 5.0), 0.0);
        assertEquals(100.0, instance.add(40.0, 60.0), 0.0);

        // Pruebas con negativos
        assertEquals(-5.0, instance.add(-2.0, -3.0), 0.0);
        assertEquals(-15.0, instance.add(-10.0, -5.0), 0.0);
        assertEquals(-100.0, instance.add(-40.0, -60.0), 0.0);

        // Pruebas con decimales
        assertEquals(5.5, instance.add(2.2, 3.3), 0.0001);
        assertEquals(10.75, instance.add(5.25, 5.5), 0.0001);
        assertEquals(1.5, instance.add(0.75, 0.75), 0.0001);
    }

    /**
     * Juan Manuel Romero Redondo
     */
    @Test
    void testSubstract() {
        //Caso base y prueba unitaria
        System.out.println("substract");
        double number1 = 0.0;
        double number2 = 0.0;
        Calculando instance = new Calculando();
        double expResult = 0.0;
        double result = instance.substract(number1, number2);
        assertEquals(expResult, result, 0.0);

        // Pruebas con positivos
        assertEquals(1.0, instance.substract(5.0, 4.0), 0.0);
        assertEquals(5.0, instance.substract(10.0, 5.0), 0.0);
        assertEquals(40.0, instance.substract(100.0, 60.0), 0.0);

        // Pruebas con negativos
        assertEquals(1.0, instance.substract(-2.0, -3.0), 0.0);
        assertEquals(-5.0, instance.substract(-10.0, -5.0), 0.0);
        assertEquals(20.0, instance.substract(-40.0, -60.0), 0.0);

        // Pruebas con decimales
        assertEquals(1.1, instance.substract(5.5, 4.4), 0.0001);
        assertEquals(2.5, instance.substract(5.75, 3.25), 0.0001);
        assertEquals(0.5, instance.substract(1.25, 0.75), 0.0001);
    }

    /**
     * Juan Manuel Romero Redondo
     */
    @Test
    void testMultiply() {
        //Caso base y prueba unitaria
        System.out.println("multiply");
        double number1 = 0.0;
        double number2 = 0.0;
        Calculando instance = new Calculando();
        double expResult = 0.0;
        double result = instance.multiply(number1, number2);
        assertEquals(expResult, result, 0.0);

        // Pruebas con positivos
        assertEquals(6.0, instance.multiply(2.0, 3.0), 0.0);
        assertEquals(50.0, instance.multiply(10.0, 5.0), 0.0);
        assertEquals(2400.0, instance.multiply(40.0, 60.0), 0.0);

        // Pruebas con negativos
        assertEquals(6.0, instance.multiply(-2.0, -3.0), 0.0);
        assertEquals(50.0, instance.multiply(-10.0, -5.0), 0.0);
        assertEquals(2400.0, instance.multiply(-40.0, -60.0), 0.0);

        // Pruebas con decimales
        assertEquals(7.26, instance.multiply(2.2, 3.3), 0.0001);
        assertEquals(28.875, instance.multiply(5.25, 5.5), 0.0001);
        assertEquals(0.5625, instance.multiply(0.75, 0.75), 0.0001);
    }

    /**
     * Juan Manuel Romero Redondo
     */
    @Test
    void testDivide() {
        //Caso base y prueba unitaria
        System.out.println("divide");
        double number1 = 0.0;
        double number2 = 0.0;
        Calculando instance = new Calculando();
        double expResult = 0.0;
        double result = instance.divide(number1, number2);
        assertEquals(expResult, result, 0.0);

        // Pruebas con positivos
        assertEquals(2.0, instance.divide(10.0, 5.0), 0.0);
        assertEquals(5.0, instance.divide(25.0, 5.0), 0.0);
        assertEquals(4.0, instance.divide(100.0, 25.0), 0.0);

        // Pruebas con negativos
        assertEquals(2.0, instance.divide(-10.0, -5.0), 0.0);
        assertEquals(5.0, instance.divide(-25.0, -5.0), 0.0);
        assertEquals(4.0, instance.divide(-100.0, -25.0), 0.0);

        // Pruebas con decimales
        assertEquals(2.0, instance.divide(5.5, 2.75), 0.0001);
        assertEquals(2.5, instance.divide(6.25, 2.5), 0.0001);
        assertEquals(1.5, instance.divide(0.75, 0.5), 0.0001);

        //Prueba con infinito
        assertEquals(Double.POSITIVE_INFINITY, instance.divide(Double.POSITIVE_INFINITY, 5.0), 0.0);
        assertEquals(Double.NEGATIVE_INFINITY, instance.divide(Double.NEGATIVE_INFINITY, 5.0), 0.0);
    }

    /**
     * Juan Manuel Romero Redondo
     */
    @Test
    void testIntegracion() {
        Main main = new Main();
        // assertEquals(0, main.pruebaIntegracion(), 0.0);
        //Prueba de regresión
        assertEquals(2, main.pruebaIntegracion(), 0.0);
    }
}