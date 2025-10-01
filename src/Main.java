//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int numero=  125;
        boolean multiplo3= (numero % 3 == 0);
        boolean multiplo5= (numero % 5 == 0);
        boolean multiplo7= (numero % 7 == 0);
        System.out.println(" El numero " + numero + " es multiplo de 3 " + multiplo3 );
        System.out.println(" El numero " + numero +" es multiplo de 5 " + multiplo5 );
        System.out.println(" El numero " + numero +" es multiplo de 7 " + multiplo7);

    }
}