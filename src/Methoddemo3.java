import java.util.Scanner;

public class Methoddemo3 {
    public static void main(String[] args){

        //定义一个方法判断一个数是否存在这个数组里
        int[] arr = {11,22,33,44,55};

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的数字：");
        int number = sc.nextInt();

        System.out.println(ifExisted(arr, number));
    }

    public static boolean ifExisted(int arr[], int number){
        for(int i = 0;i < arr.length;i++){
            if(arr[i] == number){
                return true;
            }
        }
        return false;
    }
}
