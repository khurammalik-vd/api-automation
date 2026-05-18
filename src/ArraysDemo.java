public class ArraysDemo {

    //Arrays:  Container which stores multiple values of same data type is called Array
    public static void main(String[] args) {

        int a[] = new int[5]; //Declare an Array and allocates memory for the variable
        a[0] = 2;
        a[1] = 6;
        a[2] = 1;
        a[3] = 9;
        a[4] = 12;


        for (int i = 0; i < a.length; i++) {
            System.out.println("Array a values: " + a[i]);
        }

        int b[] = {1, 4, 5, 7, 9};
        for (int j = 0; j < b.length; j++) {
            System.out.println("Arrya b values: " + b[j]); //directly passing the values to arrary and memory is allocated dynamically

        }
    }
}
