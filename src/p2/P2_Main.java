package p2;

public class P2_Main {
    public static void main(String args []){
        System.out.println(shortenToLowerCase("RindFLEischEtikettierung", 13));

    }
    public static String shortenToLowerCase(String input,int shortenBy) {
        if (shortenBy >= input.length()){
            return"";
        }


        String shortened = input.substring(0, input.length() - shortenBy);
        return shortened.toLowerCase();
    }



}
