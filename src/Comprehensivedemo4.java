public class Comprehensivedemo4 {
    public static void main(String[] args){

        //数组元素的复制：把一个数组的元素复制到另一个新数组去

        int[] arr = {1, 2, 3, 4, 5};
        int[] arr2 = new int[arr.length];
        copyArray(arr, arr2);
    }

    public static void copyArray(int[] arr, int[] arr2){
        for(int i = 0; i < arr.length; i++){
            arr2[i] = arr[i];
        }

        System.out.print("{");
        for(int i = 0;i < arr2.length;i++){
            System.out.print(arr2[i] + ", ");
        }
        System.out.print("}");
    }
}
