
public class MergeSort {

    static void merge(int a[], int left, int mid, int right) {

        int temp[] = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= right) {
            if (a[i] > a[j]) {
                temp[k] = a[i];
                i++;
            } else {
                temp[k] = a[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }
        while (j <= right) {
            temp[k] = a[j];
            j++;
            k++;
        }
        for (i = 0; i < temp.length; i++) {
            a[left + i] = temp[i];
        }
    }
    static void mergeSort(int a[], int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(a, left, mid);
            mergeSort(a, mid + 1, right);

            merge(a, left, mid, right);
        }
    }
    public static void main(String[] args) {
        int a[] = {50, 20, 40, 10, 30};
        mergeSort(a, 0, a.length - 1);
        System.out.println("Descending Order:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
