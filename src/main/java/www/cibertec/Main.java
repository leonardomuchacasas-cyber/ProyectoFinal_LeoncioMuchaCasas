package www.cibertec;

public class Main {

    public static void main(String[] args) {
        String figura1 = "cuadrado";
        double lado = 5.0;

        String figura2 = "rectangulo";
        double base1 = 6.0;
        double altura1 = 3.0;

        String figura3 = "triangulo";
        double base2 = 8.0;
        double altura2 = 4.0;

        String figura4 = "circulo";
        double radio = 2.5;

        int opcionMenu = 1;
        boolean debeMostrarTabla = true;

        calcularFigura(figura1, lado, 0);
        calcularFigura(figura2, base1, altura1);
        calcularFigura(figura3, base2, altura2);
        calcularFigura(figura4, radio, 0);

        switch (opcionMenu) {
            case 1:
                System.out.println("\nModo: calculo individual de figuras.");
                break;
            case 2:
                System.out.println("\nModo: solo tabla de circulos.");
                break;
            default:
                System.out.println("\nModo no reconocido.");
        }

        if (debeMostrarTabla) {
            mostrarTablaCirculos();
        }
    }

    static void calcularFigura(String figura, double medida1, double medida2) {
        double area;

        if (figura.equals("cuadrado")) {
            area = medida1 * medida1;
        } else if (figura.equals("rectangulo")) {
            area = medida1 * medida2;
        } else if (figura.equals("triangulo")) {
            area = (medida1 * medida2) / 2;
        } else if (figura.equals("circulo")) {
            area = 3.1416 * medida1 * medida1;
        } else {
            System.out.println("Figura no reconocida: " + figura);
            return;
        }

        mostrarResultado(figura, area);
    }

    static void mostrarResultado(String figura, double area) {
        System.out.println("Area (" + figura + "): " + area);
    }

    static void mostrarTablaCirculos() {
        System.out.println("\nRadio | Area");

        for (int radio = 1; radio <= 10; radio++) {
            double area = 3.1416 * radio * radio;
            System.out.println(radio + " | " + area);
        }
    }
}
