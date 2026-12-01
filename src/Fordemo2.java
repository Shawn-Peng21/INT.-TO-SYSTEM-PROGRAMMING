import java.util.Scanner;

public class Fordemo2 {
    public static void main(String[] args){

        //平方根
        Scanner i = new Scanner(System.in);
        System.out. println("请输入你的数字：");
        int number = i.nextInt();

        for(int j = 1;j < number;j++){
            if(j * j <= number && (j+1) * (j+1) > number){
                System.out.println("这个数字的平方根是:" + j);
            }
        }
    }
}
