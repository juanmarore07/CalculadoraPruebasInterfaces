public class Main {
    /**
     * Juan Manuel Romero Redondo
     * Esta función simplemente nos muestra en la consola que se está ejecutando la clase Main
     * dicha función es double y siempre devuelve 0, ya que sino no devolvería para poder evaluarla
     * en el apartado de los tests
     * @return
     */
    public double pruebaIntegracion() {
//        System.out.println("Ejecutando el Main");
//        return 0;
        //Prueba de regresión
        Calculando c = new Calculando();
        return c.divide(2,1);
    }
}