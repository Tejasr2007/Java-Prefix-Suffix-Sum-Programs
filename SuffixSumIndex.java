
public class SuffixSumIndex {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};
        int len = arr.length;

        int k = 2;

        int[] suffix = new int[len];

        suffix[len - 1] = arr[len - 1];

        for(int i = len - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        System.out.println("Suffix Sum : " + suffix[k]);
    }
}
