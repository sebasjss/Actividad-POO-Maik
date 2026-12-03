import java.util.HashMap;
import java.util.Scanner;

public class PaisesCapitales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> capitales = new HashMap<>();

        System.out.print("¿Cuántos países vas a ingresar? ");
        int cantidad = Integer.parseInt(sc.nextLine());

        String[] repetir = new String[cantidad];
        for (String vuelta : repetir) {
            System.out.print("País: ");
            String pais = sc.nextLine();
            System.out.print("Capital de " + pais + ": ");
            String capital = sc.nextLine();
            capitales.put(pais, capital);
        }

        System.out.println("Datos guardados:");
        for (String p : capitales.keySet()) {
            System.out.println(p + " -> " + capitales.get(p));
        }

        System.out.print("¿De qué país quieres ver la capital? ");
        String buscado = sc.nextLine();

        if (capitales.containsKey(buscado)) {
            System.out.println("La capital de " + buscado + " es " + capitales.get(buscado));
        } else {
            System.out.println("Ese país no está en el mapa.");
        }
    }
}
