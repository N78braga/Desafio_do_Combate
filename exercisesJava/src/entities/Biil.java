/* 
Em um bar, o ingresso custa 10 reais para homens e 8 reais para mulheres. 
Cada cerveja custa 5 reais, cada refrigerante 3 reais e cada espetinho custa 7. 
Além disso, o bar cobra uma taxa de couvert artístico no valor de 4 reais, 
porém, se o valor gasto com consumo for superior a 30 reais, 
o couvert artístico não é cobrado. Fazer um programa para ler os seguintes 
dados de um cliente do bar: sexo (F ou M), quantidade de cervejas, 
refrigerantes e espetinhos consumidos. O programa deve então mostrar 
um relatório com a conta a ser paga pelo cliente. 

 Biil

 -gender: char
 -beer: int
 -barbecue: int
 -sotDink: int
 
 +cover(): double 
 +feeding(): double 
 +ticket(): double
 +total(): double
*/

package entities;

public class Biil {

    private static final double TICKET_MAN = 10.00;
    private static final double TICKET_WOMAN = 8.00;
    private static final double BEER_VALEU = 5.00;
    private static final double SOFTDRINK_VALUE = 3.00;
    private static final double BARBECUE_VALUE = 7.00;
    private static final double ARTIST_VALUE = 4.00;

    public char gender;
    public int beer;
    public int barbecue;
    public int softDrink;

    public double cover() {

        if (feeding() < 30.00) {
            return ARTIST_VALUE;
        } else {
            return 0.0;
        }
    }

    public double feeding() {
        double consumptionValue = (beer * BEER_VALEU) + (softDrink * SOFTDRINK_VALUE) + (barbecue * BARBECUE_VALUE);
        return consumptionValue;
    }

    public double ticket() {

        if (gender == 'M') {
            return TICKET_MAN;
        } else if (gender == 'F') {
            return TICKET_WOMAN;
        } else {
            return 0.0;
        }

    }

    public double total() {
        return ticket() + feeding() + cover();
    }
}
