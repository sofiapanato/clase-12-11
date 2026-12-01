public class Geometria {
    //metodo estatico para calcular el area de un cuadrado
    public static double areaCuadrado(double lado){
        return lado*lado;
    }

    //metodo estatico para calvcular el area de un cirvculo
    public static double areaCirculo(double radio){
        return Math.PI * radio * radio;
    }

    //metodo estatico para calcular el area de un rectangulo
    public static double areaRectangulo(double base, double altura){
        return base * altura;
    }
}