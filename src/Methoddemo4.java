public class Methoddemo4 {
    public static void main(String[] args) {

        /*复制数组：定义一个方法 copyOfRange(int[] arr, int from, int to)
                   将数组从索引from开始，到索引to结束的元素复制到新数组，并将新数组返回
         */
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        copyOfRange(arr, 3, 7);
    }
    public static void copyOfRange(int[] arr, int from, int to){
        int[] arr2 = new int[to - from];
        int j = 0;
        for(int i = from;i < to;i++){
            arr2[j++] = arr[i];
        }

        System.out.print("{");
        for(j = 0;j < arr2.length;j++){
            System.out.print(arr2[j] + ", ");
        }
        System.out.print("}");
    }
}
