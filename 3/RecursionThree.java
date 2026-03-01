package excersises;

/* 3. Write a recursive solution to check whether the given number is Palindrome or not. You can
have public utility method and private a recursive method. Return a boolean value. Do not
convert your input to String. Solve it as only using int type to check a Palindrome number.
Example: If you input an int value 121 – return true
If your input is negative return false.
If the input is 102 return false*/

public class RecursionThree {

    static void main(String[] args) {
        int input =12321;
        int salidas = reverse(input,0);
        System.out.println(salidas);

        System.out.println(isAPalyndrome( input, salidas));

    }

    public static boolean isAPalyndrome (int a, int b){
        if (a == b){
            return true;
        }
        else {
            return false;
        }
    }

    private static int reverse(int numero, int acumulado) {
        if (numero == 0) {
            return acumulado;
        }

        int nuevoAcumulado = (acumulado * 10) + (numero % 10);
        return reverse(numero / 10, nuevoAcumulado);
    }
}
