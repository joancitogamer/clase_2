import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1. Crear una lista de números de tamaño 6
        List<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        numeros.add(40);
        numeros.add(50);
        numeros.add(60);

        // 2. Sumar los valores de la lista usando foreach
        int suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        System.out.println("La suma de los números es: " + suma);

        // 3. Crear una lista de nombres
        List<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Carlos");
        nombres.add("María");
        nombres.add("Pedro");
        nombres.add("Lucía");

        System.out.println("\n--- Imprimiendo nombres con FOR ---");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println(nombres.get(i));
        }

        System.out.println("\n--- Imprimiendo nombres con FOREACH ---");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }

        System.out.println("\n--- Imprimiendo nombres con WHILE ---");
        int i = 0;
        while (i < nombres.size()) {
            System.out.println(nombres.get(i));
            i++;
        }
    }
}
