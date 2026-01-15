import java.util.Scanner;

public class calculoiva {
    public static void main(String[] args) {
        
        final double IVA = .16;
        double producto1, producto2, producto3, total, pretotal;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido al sistema de calculo del IVA");

        System.out.println("Escriba el precio de su primer producto.");
        producto1 = scanner.nextDouble();
        System.out.println("Escriba el precio de su segundo producto: ");
        producto2 = scanner.nextDouble();
        System.out.println("Escriba el precio de su tercer producto: ");
        producto3 = scanner.nextDouble();

        pretotal = (producto1 + producto2 + producto3) * IVA;
        total = (producto1 + producto2 + producto3) * pretotal;

        System.out.println(" Precio final: "+total);



    }
}