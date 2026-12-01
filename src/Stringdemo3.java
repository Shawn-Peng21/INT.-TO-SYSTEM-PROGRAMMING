public class Stringdemo3 {

    //字符串的拼接和反转

    public static void main(String[] args){
        int[] arr = {1, 2, 3};
        System.out.println(toString(arr));
        String arr2 = "abcd";
        System.out.println(reverseString(arr2));
    }

    public static String toString(int[] arr){
        assert arr != null;
        assert arr.length != 0;
        String result = "[";
        for(int i = 0;i < arr.length;i++){
            result = result + arr[i] + ", ";
        }
        result += "]";
        return result;
    }

    public static String reverseString(String arr){
        String result = "";
        for(int i = arr.length() - 1;i >= 0;i--){
            char c = arr.charAt(i);
            result = result + c;
        }
        return result;
    }
}
