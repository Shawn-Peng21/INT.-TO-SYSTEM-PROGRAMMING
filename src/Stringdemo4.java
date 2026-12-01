import java.util.Scanner;

public class Stringdemo4 {

    //金额转换： 2135 ---> 零百零拾零万贰千壹百三拾伍元

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的金额：");
        int money = sc.nextInt();

        printTransformation(transformMoney(money));
    }

    public static String[] transformMoney(int money){
        String[] m = new String[7];
        int c = 0;
        for(int i = m.length;i > 0 && money > 0;i--){
            c = money % 10;
            money = money / 10;
            m[i - 1] = transformNumber(c);
        }
        return m;
    }

    public static String transformNumber(int number){
        String[] arr = {"零", "壹", "贰", "三", "四", "伍", "六", "七", "八", "九"};
        return arr[number];
    }

    public static void printTransformation(String[] m){
        String[] arr2 = {"百", "拾", "万", "千", "百", "拾", "元"};
        for(int i = 0, j = 0;i < m.length && j < arr2.length;i++, j++){
            if(m[i] == null){
                System.out.print("零" + arr2[j]);
            }else{
                System.out.print(m[i] + arr2[j]);
            }
        }
    }
}
