public class main {
    public static void main(String[] args) {
        int[] array = {3,45,6,2,1,6,8,65,8};

        insertSort iSort = new insertSort(array);

        iSort.sort();

        iSort.printArray();

    }
}
