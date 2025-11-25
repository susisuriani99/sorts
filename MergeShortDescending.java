public class MergeShortDescending {
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
        L[i] = arr[left + i];

        for (int j = 0; j < n2; j++)
        R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        //ubah perbandingan menjadi descending
        while (i < n1 && j < n2) {
            if (L[i] >= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        //copy sisa elemen
        while(i < n1) {
            arr[k] = L[i];
        i++;
        k++;
        }
        
        while(i < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if(left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void main(String[] args) {
        int[] data = {45,12,78,33,90,21,56,10};

        System.out.println("Data sebelum diurutkan");
        for (int d : data) System.out.println(d + " ");

        mergeSort(data,0, data.length - 1);

        System.out.println("Data setelah diurutkan (Descending - Merge Sort):");
        for (int d : data) System.out.println(d + " ");
    }
}