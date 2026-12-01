public class PruebaEstatico {
    public static void main(String[] args) {
        System.out.println("----- CALCULO DE AREAS ----- \n");

        double cuadrado = Geometria.areaCuadrado(5);
        double circulo = Geometria.areaCirculo(3);
        double rectangulo = Geometria.areaRectangulo(4, 6);

        System.out.println("Area del cuadrado: "+cuadrado);
        System.out.println("Area del circulo: "+circulo);
        System.out.println("Area del rectangulo: "+rectangulo);

    }
}
