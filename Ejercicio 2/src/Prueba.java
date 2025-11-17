public class Prueba {
    public static void main(String[] args) {

        Figura[] figuras = new Figura[3];

        figuras[0] = new Circulo(5);
        figuras[1] = new Rectangulo(4, 7);
        figuras[2] = new Circulo(2.5);

        for (Figura f : figuras) {
            System.out.println(f.getNombre() + " - Area: " + f.calcularArea());
        }
    }
}
