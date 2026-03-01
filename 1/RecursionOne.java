package excersises;

/*Using recursion to find the minimum character in the given string input.
If your input is “akel” in return ‘a’*/

public class RecursionOne {
    public static void main(String[] args) {
        String s = "akel";
        System.out.println(recursion(s));

    }

    public static char recursion(String a) {
        //base case
        if (a.length() == 1) {
            return a.charAt(0);
        }

        char initial = a.charAt(0);
        //recursive step
        char remain = recursion(a.substring(1));


        if (initial < remain) {
            return initial;
        } else {
            return remain;
        }
    }
}
