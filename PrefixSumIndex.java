
public class PrefixSumIndex {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};
        int len = arr.length;

        int k = 3;

        int[] prefix = new int[len];

        prefix[0] = arr[0];

        for(int i = 1; i < len; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Prefix Sum : " + prefix[k]);
    }
}
