import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sismos> listaSismos = new ArrayList<>();
        try {
            System.out.println("Region: ");
            String region = sc.next();

            System.out.println("Epicentro: ");
            String epicentro = sc.next();

            System.out.println("Magnitud: ");
            float magnitud = sc.nextFloat();

            Sismos s = new Sismos(region, epicentro, magnitud);

            listaSismos.add(s);

            System.out.println("Se registro un sismo");
            System.out.println(s);

        }
        catch (InputMismatchException e) {
            System.out.println("La magnitud no es float");
        }
        catch (SismoInvalidoException e) {
            System.out.println("eeerrooooor " + e.getMessage());
        }
    }
}

