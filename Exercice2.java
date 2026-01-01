public class Exercice2 {
    public static void main(String[] args) {

        int x = 2, y = 5, z;
        z = x++ + y;
        System.out.println("z = " + z + ", x = " + x);
        int compteur = 12;
        if (compteur > 10) {
            System.out.println("compteur est plus grand que 10");
        }
        int total = 50;
        total -= --x;
        System.out.println("total après décrémentation = " + total);

        int q = 17, diviseur = 5;
        q = q % diviseur;
        System.out.println("reste q/diviseur = " + q);
        q %= diviseur;
        System.out.println("reste q/diviseur = " + q);

        int somme = 0;
        x = 1;
        while (x <= 10) {
            somme += x;
            x++;
        }
        System.out.println("la somme des entiers de 1 à 10 vaut : " + somme);
    }
}
