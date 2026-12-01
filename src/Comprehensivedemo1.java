import java.util.Scanner;

public class Comprehensivedemo1 {
    public static void main(String[] args){

        /* 卖飞机票：输入机票原价，月份，头等舱or经济舱
                   旺季（5-10月）头等舱9折，经济舱8.5折
                   淡季（11-次年4月）头等舱7折，经济舱6.5折
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入机票原价：");
        int price = sc.nextInt();

        System.out.println("请输入购买月份：");
        int month = sc.nextInt();

        System.out.println("请输入头等舱:0, or经济舱:1 ：");
        int seat = sc.nextInt();

        System.out.println("最后的价格是："+ getPrice(price, month, seat));
    }

    public static int getPrice(int price, int month, int seat){
        if(month <= 10 && month >= 5){
            if(seat == 0){
                 return price = (int) (0.9 * price);
            }
            if(seat == 1){
                 return price = (int) (0.85 * price);
            }
        }

        if((month <= 4 && month >= 1) || (month >= 11 && month <= 12)){
            if(seat == 0){
                return price = (int) (0.7 * price);
            }
            if(seat == 1){
                return price = (int) (0.65 * price);
            }
        }
        System.out.println("不符合要求：");
        return price;
    }
}
