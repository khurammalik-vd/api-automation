public class multiDimensionalArray {

    public static void main (String[] args){

     // Multi Dimensional Array each value contains two arguements x(Row) and y(col)

        // a[row][column]
        // 2 4 5
        // 3 4 7
       /* int a[][] = new int[2][3];
        a[0][0]=2;
        a[0][1]=4;
        a[0][2]=5;
        a[1][0]=3;
        a[1][1]=4;
        a[1][2]=7;*/

        int a[][]= {{2,4,5}, {3,4,7}};
        for (int i=0; i < a.length; i++){
            for (int j=0; j < a[i].length; j++){
                System.out.println(a[i][j] + "");
            }
            System.out.println();
        }


    }
}
