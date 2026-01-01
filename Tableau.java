import java.util.Arrays;

public class Tableau {
    public static void main(String[] args) {
        int[] tab = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        int somme = 0;
        for (int i = 0; i < tab.length; i++) {
            somme += tab[i];
        }
        System.out.println("Somme des éléments = " + somme);

        int[] tabInverse = new int[tab.length];
        for (int i = 0; i < tab.length; i++) {
            tabInverse[i] = tab[tab.length - 1 - i];
        }
        System.out.println("Tableau inversé : " + Arrays.toString(tabInverse));
    }
}
