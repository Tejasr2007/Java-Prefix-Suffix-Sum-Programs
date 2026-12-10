public class PrefixSum{
    public static void main(String[] args) {
        int[] arr = {2 , 4 , 6 , 8 , 10};
        int len = arr.length;

        int[] PrefixSum = new int[len];

        PrefixSum[0] = arr[0];

        for(int i = 1 ; i<len ; i++){
            PrefixSum[i] = PrefixSum[i - 1]+arr[i];
        }
        for(int i = 0 ; i < len; i++){
            System.out.println(PrefixSum[i] + "");
        }

    }
}