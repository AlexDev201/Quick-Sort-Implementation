public class QuickSort {
    int partition(int arr[], int low, int high) {
        //pivote: guarda el ultimo elemento del sub arreglo
        int pivot = arr[high];
        int i = (low - 1); // índice del menor elemento

        for (int j = low; j < high; j++) {
            // Si el elemento actual es menor o igual al pivote
            if (arr[j] <= pivot) {
                i++;
                // intercambio arr[i] y arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Intercambiamos el pivote al lugar correcto
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    void sort(int arr[], int startIndex, int endIndex){
        if(startIndex < endIndex){
            int pi = partition(arr,startIndex,endIndex);
            sort(arr,startIndex, pi-1);
            sort(arr, pi+1, endIndex);
        }
    }

}
