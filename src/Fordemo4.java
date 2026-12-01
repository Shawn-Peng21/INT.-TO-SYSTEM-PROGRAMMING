import java.util.Random;

import java.util.Scanner;

public class Fordemo4 {
    public static void main(String[] args){

        //猜数字小游戏 1-100
        Random r = new Random();
        int value = r.nextInt(100) + 1;

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("请输入你的数字：");
            int guessNumber = sc.nextInt();
            if(guessNumber < value){
                System.out.println("小了");
            }else if(guessNumber > value){
                System.out.println("大了");
            }else{
                System.out.println("恭喜你猜中了！");
                break;
            }
        }
    }
}
