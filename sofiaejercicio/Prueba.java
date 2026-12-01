public class Prueba {
    public static void main(String[] args) {
        System.out.println("-----CONVERSIONES-----");
        double metros =Conversor.kmam(3);
        double centimetros = Conversor.macm(30);
        double fahrenheit = Conversor.caf(32);

        System.out.println("Kilometros a metros: "+metros);
        System.out.println("Metros a centimetros: "+centimetros);
        System.out.println("Grados celsius a grados Fahrenheit: "+fahrenheit);
    }
    
}
