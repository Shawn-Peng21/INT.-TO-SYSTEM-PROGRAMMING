import java.util.Random;

public class Arraydemo4 {
    public static void main(String[] args){

        //打乱数据
        int[] arr = {1, 2, 3, 4, 5};
        int temp = 0;
        Random r = new Random();
        for(int i = 0;i < arr.length;i++){
            int randomIndex = r.nextInt(arr.length);
                temp = arr[i];
                arr[i] = arr[randomIndex];
                arr[randomIndex] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}
