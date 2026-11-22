package SLO.P04;

public class Polja {


    static void main(String[] args) {

        int[] vrednosti = {10,2,5,8,14,1,100};
        int target = 3;

        for(int i = 0; i < vrednosti.length; i++){
            if(vrednosti[i] == target){
                System.out.println("Vrednost " + target +
                        " je vsebovana v polju na indeksu: "+ i);
                break;
            }
        }
        int[] polje =  {10,2,5,8,100,5,10,14,1};
        printPolje(polje);
        bubblesort(polje);
        printPolje(polje);

        int[] polje2 =  {10,2,5,8,100,5,10,14,1};
        printPolje(polje2);
        insertionSort(polje2);
        printPolje(polje2);
        System.out.println("--------------");
        //2D polja - array of arrays
        int[][] matrika = new int[3][3];

        int[] vrstica1 = {1,2,3};
        int[] vrstica2 = {4,5,6};
        int[] vrstica3 = {7,8,9};

        matrika[0] = vrstica1;
        matrika[1] = vrstica2;
        matrika[2] = vrstica3;
        printMatrix(matrika);

        System.out.println(matrika[0][2]);  // matrika[vrstica][stolpec]
        System.out.println(matrika[1][1]);

        matrika[1][1] = 100;
        printMatrix(matrika);

        System.out.println("-----");
        int[] novaVrstica = {3,3,3,3,8};
        matrika[1] = novaVrstica;
        printMatrix(matrika);

        //3d matrike
        int[][][] m3d = {
                {
                        {1,2},{3,4}
                },
                {
                        {5,6},{7,8}
                }
        };

        int[][] m2d = {
                {3,2,1},
                {6,5,4},
                {7,8,9,10,100}
        };
        printMatrix(m2d);

        //urejanje matrik
        insertionSort(m2d[0]);
        insertionSort(m2d[1]);
        insertionSort(m2d[2]);
        printMatrix(m2d);
        // Kako uredit cez stolpce? domaca naloga
    }
    public static void printMatrix(int[][] m){
        for (int i = 0; i < m.length; i++) { //vrstice
            for (int j = 0; j < m[i].length; j++) { // stolpci
                System.out.print(m[i][j] +" ");
            }
            System.out.println();
        }
    }

    public static void printPolje(int[] polje){
        for (int el : polje){
            System.out.print(el+ " ");
        }
        System.out.println();
    }

    public static void insertionSort(int[] a){
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i;
            while( j > 0 && a[j-1] > key){
                a[j] = a[j-1];
                j--;
            }
            a[j] = key;
        }
    }

    public static void bubblesort(int[] a){
        for (int i = 0; i < a.length; i++) {
            for (int j = 1; j < a.length -i ; j++) {
                if( a[j-1] > a[j] ){//swap
                    int tmp = a[j-1];
                    a[j-1] = a[j];
                    a[j] = tmp;
                }
            }
        }
    }


}
