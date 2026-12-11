public class Calculando {

    /**
     * Juan Manuel Romero Redondo
     * Este metodo nos permite sumar dos números con decimales
     * @param number1
     * @param number2
     * @return
     */
    public double add (double number1, double number2) {
        return number1 + number2;
    }

    /**
     * Juan Manuel Romero Redondo
     * Este metodo nos permite restar dos números con decimales
     * @param number1
     * @param number2
     * @return
     */
    public double substract (double number1, double number2) {
        return number1 - number2;
    }

    /**
     * Juan Manuel Romero Redondo
     * Este metodo nos permite multiplicar dos
     * números con decimales
     * @param number1
     * @param number2
     * @return
     */
    public double multiply (double number1, double number2) {
        return number1 * number2;
    }

    /**
     * Juan Manuel Romero Redondo
     * Este metodo nos permite dividir el primer número que introduzcamos
     * con el segundo número, dichos números pueden ser decimales
     * @param number1
     * @param number2
     * @return
     */
    public double divide (double number1, double number2) {
        if (number1 == 0 || number2 == 0) {
            return 0;
        }
        else if (Double.isInfinite(number1) || Double.isInfinite(number2)) {
            if (number1 < 0 && number2 < 0) {
                return Double.POSITIVE_INFINITY;
            }
            else if (number1 < 0 || number2 < 0) {
                return Double.NEGATIVE_INFINITY;
            }
            return Double.POSITIVE_INFINITY;

        }
        return number1 / number2;
    }

    public void pruebaCapacidad() {
        
    }
}
