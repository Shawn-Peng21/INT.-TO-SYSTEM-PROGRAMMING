public class Methoddemo2 {
    public static void main(String[] args){

        //设计一个方法求数组最大值，并将最大值返回
        int[] arr = {11, 22, 47, 44, 21};

        System.out.println(printMax(arr));
    }

    public static int printMax(int arr[]){
        int max = arr[0];
        for(int i = 0;i < arr.length;i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }
}
