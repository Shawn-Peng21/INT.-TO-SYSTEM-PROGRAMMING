public class Methoddemo1 {
    public static void main(String[] args){

        //设计一个方法要求遍历数组，要求遍历的结果是在同一行上的
        int[] arr = {11, 22, 33, 44, 55};

        printArr(arr);
    }

    public static void printArr(int arr[]){
        System.out.print("{");
        for(int i = 0;i < arr.length;i++){
            System.out.print(arr[i] + ", ");
        }
        System.out.println("}");
    }
}
