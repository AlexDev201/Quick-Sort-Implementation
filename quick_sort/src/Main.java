import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] array = {65,42,87,43,21,1,-5,6};
        int n = array.length;

        QuickSort quickSort = new QuickSort();
        quickSort.sort(array,0,n-1);

        for (int i = 0; i <n; ++i){
            System.out.println(array[i] + " ");
        }
        }
}