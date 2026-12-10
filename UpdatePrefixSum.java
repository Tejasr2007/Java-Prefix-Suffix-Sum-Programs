
public class UpdatePrefixSum {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};
        int len = arr.length;

        int[] prefix = new int[len];

        arr[2] = 20;

        prefix[0] = arr[0];

        for(int i = 1; i < len; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        for(int i = 0; i < len; i++) {
            System.out.print(prefix[i] + " ");
        }

        System.out.println();

        int l = 1;
        int r = 3;

        int sum;

        if(l == 0) {
            sum = prefix[r];
        } else {
            sum = prefix[r] - prefix[l - 1];
        }

        System.out.println("Range Sum : " + sum);
    }
}
