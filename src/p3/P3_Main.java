package p3;
import java.util.Arrays;
public class P3_Main {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(elementwiseMultiply(new int [] {-2,0},new int [] {4,2,6})));
        System.out.println(areOrthogonal(new int [] {-2,0},new int [] {4,2,6}));
    }
    public static int[] elementwiseMultiply(int[] arr1, int [] arr2){
        if (arr1.length != arr2.length){
            int[] Null=new int[0];
            return Null;

        }
        int[] result = new int[arr1.length];
        for (int i = 0; i < arr1.length; i++){
            result[i] = arr1[i] * arr2[i];
        }
        return result;
    }
    //Teil2
    public static boolean areOrthogonal(int[] arr1, int[] arr2){
        int[] multiplied = elementwiseMultiply(arr1, arr2);
        int sum=0;
        for (int i = 0; i < multiplied.length; i++){
            sum+=multiplied[i];
        }
        if(multiplied.length==0){
            return false;
        }
        if (sum==0){
            return true;
        }
        return false;

    }
}
