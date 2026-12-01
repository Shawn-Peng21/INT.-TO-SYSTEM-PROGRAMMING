public class Arraydemo1 {
    public static void main(String[] args){

        //求最值
         int[] arr = {11,22,47,44,21};
         int max = arr[0];
         for(int i = 0;i < arr.length;i++){
             if(arr[i] > max){
                 max = arr[i];
             }
         }
         System.out.println(max);
    }
}
