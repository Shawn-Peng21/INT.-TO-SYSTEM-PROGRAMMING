import java.util.Scanner;

public class Fordemo3 {
    public static void main(String[] args){

        //判断一个数字是否是质数
        Scanner i = new Scanner(System.in);
        System.out.println("请输入你的数字：");
        int number = i.nextInt();

        for(int j = 2;j < number;j++){
            if(number % j == 0){
                System.out.println("这个数字不是质数");
                break;
            }else{
                System.out.println("这个数字是质数");
                break;
            }
        }
    }
}
