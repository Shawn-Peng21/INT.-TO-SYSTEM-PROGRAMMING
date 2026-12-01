import java.util.Random;
import java.util.Scanner;

public class Comprehensivedemo9 {
    public static void main(String[] args){

        /*双色球系统：投注号码由六个红色号码，和一个蓝色号码组成。
                    红色号码从1-33，蓝色号码从1-16生成。
                    随机生成中奖号码，用户输入号码，判断中奖情况
         */
        getPrice(generatingPrice());
    }

    public static int[] generatingPrice(){
        int[] priceNumber = new int[7];
        Random r = new Random();
        for(int i = 0;i < priceNumber.length - 1;i++){
            int redNumber = r.nextInt(33) + 1;
            priceNumber[i] = redNumber;
        }

        int blueNumber = r.nextInt(16) + 1;
        priceNumber[priceNumber.length - 1] = blueNumber;

        return priceNumber;
    }

    public static void getPrice(int[] priceNumber){
        Scanner sc = new Scanner(System.in);
        int[] myPrice = new int[7];
        System.out.println("请输入你的六个红色号码，和一个蓝色号码");
        for(int i = 0;i < myPrice.length;i++){
            int number = sc.nextInt();
            myPrice[i] = number;
        }

        int countRed = 0;
        int countBlue = 0;
        for(int i = 0;i < myPrice.length - 1;i++) {
            for (int j = 0; j < priceNumber.length - 1;j++){
                if (myPrice[i] == priceNumber[j]) {
                    countRed++;
                    break;
                }
            }
        }
        if(myPrice[myPrice.length - 1] == priceNumber[priceNumber.length - 1]){
            countBlue++;
        }

        if(countRed == 6 && countBlue == 1){
            System.out.println("中了1000万");
        }else if(countRed == 6 && countBlue == 0){
            System.out.println("中了500万");
        }else if(countRed == 5 && countBlue == 1){
            System.out.println("中了3000元");
        }else if((countRed == 5 && countBlue == 0) || (countRed == 4 && countBlue == 1)){
            System.out.println("中了200元");
        }else if((countRed == 4 && countBlue == 0) || (countRed == 3 && countBlue == 1) || (countRed == 3 && countBlue ==0)){
            System.out.println("中了100元");
        }else if((countRed == 2 && countBlue == 1) || (countRed == 2 && countBlue == 0) || (countRed == 1 && countBlue == 1)){
            System.out.println("中了50元");
        }else if((countRed == 1 && countBlue == 0) || (countRed == 0 && countBlue == 0)){
            System.out.println("中了10元");
        }
    }
}
