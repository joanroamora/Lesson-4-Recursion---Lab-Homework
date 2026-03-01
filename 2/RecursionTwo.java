package excersises;

/*. Write a recursive solution for reversing the given n elements of an array. Do not use
auxiliary array to store the results. Work only with the given array to reverse. Think about
the method signature and the arguments. If you want, you can have public utility method
with and private recursive method. Inputs are not necessarily in sorted order.
Before Reverse: [1, 3, 5, 7, 9, 13]
After Reverse: [13, 9, 7, 5, 3, 1] */

import java.util.Arrays;

public class RecursionTwo {

    public static void main() {
        int [] arrInt  = {1, 3, 5, 7, 9, 13};
        int positionStart = 0;
        int positionEnd = arrInt.length-1;
        //System.out.println(reverseArr (arrInt, positionStart,positionEnd));
        System.out.println(Arrays.toString(reverseArr (arrInt, positionStart,positionEnd)));
    }


    public static int [] reverseArr (int [] arrInt, int positionStart, int positionEnd){
        int middleInt = arrInt.length/2;
        if (positionStart == middleInt){
            return arrInt;
        }else{
            int temp = arrInt[positionStart];
            arrInt [positionStart] = arrInt[positionEnd];
            arrInt [positionEnd] = temp;

            return reverseArr(arrInt,positionStart+1, positionEnd-1);
        }
    }


}
