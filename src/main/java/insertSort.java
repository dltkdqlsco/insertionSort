public class insertSort {
    private int[] array;

    public insertSort(int[] array) {
        this.array = array;
    }

    public void sort() {
        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
    }

    public void printArray(){
        for(int i : array){
            System.out.print(i+" ");
        }
    }
}
