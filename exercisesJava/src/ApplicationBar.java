import java.util.Locale;
import java.util.Scanner;

import entities.Biil;

public class ApplicationBar {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Biil biil = new Biil();

        System.out.print("SEXO: ");
        biil.gender = sc.next().toUpperCase().charAt(0);
        // Válidação do sexo
        while (biil.gender != 'M' && biil.gender != 'F') {
            System.out.print("Sexo inválido! Favor digite um sexo válido: ");
            biil.gender = sc.next().toUpperCase().charAt(0);
        }

        System.out.print("Quantidade de cervejas: ");
        biil.beer = sc.nextInt();
        System.out.print("Quantidade de refrigerantes: ");
        biil.softDrink = sc.nextInt();
        System.out.print("Quantidades de espetinhos: ");
        biil.barbecue = sc.nextInt();

        double feeding = biil.feeding();

        System.out.println("RELATÓRIO:");
        System.out.printf("Consumo = R$ %.2f\n", biil.feeding());

        // válidando se vai ser pago ou não o artista
        if (feeding < 30) {
            System.out.printf("Couvert = R$ %.2f\n", biil.cover());
        } else {
            System.out.println("Isento de Couvert");
        }

        System.out.printf("Ingresso = R$ %.2f\n", biil.ticket());

        System.out.println();
        System.out.printf("Valor a pagar = R$ %.2f\n", biil.total());

        sc.close();

    }
}
