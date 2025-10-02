import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Allo Calculatrice simple ===");
        System.out.print("Entrez le premier nombre : ");
        double a = sc.nextDouble();

        System.out.print("Entrez le deuxième nombre : ");
        double b = sc.nextDouble();

        System.out.println("Choisissez une opération (+, -, *, /) : ");
        char op = sc.next().charAt(0);

        Operation operation = null;

        switch (op) {
            case '+':
                operation = new Addition();
                break;
            case '-':
                operation = new Soustraction();
                break;
            case '*':
                operation = new Multiplication();
                break;
            case '/':
                operation = new Division();
                break;
            default:
                System.out.println("Opération invalide !");
                System.exit(0);
        }

        double resultat = operation.calculer(a, b);
        System.out.println("Résultat = " + resultat);

        sc.close();
    }
}
