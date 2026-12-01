import java.util.Scanner;

public class Stringdemo6 {

    //数字转换为罗马数字，不可以出现字母，数字0对应“”

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String number;

        while(true){
            System.out.println("请输入你的数字：");
            number = sc.next();
            boolean flag = checkNumber(number);

            if(flag){
                break;
            }else{
                System.out.println("请重新输入数字：");
                continue;
            }
        }

        for(int i = 0;i < number.length();i++){
            char c = number.charAt(i);
            int num = c - 48;
            System.out.println(changeRoma(num));
        }
    }

    public static String changeRoma(int number){
        String[] arr = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        return arr[number];
    }

    public static boolean checkNumber(String number){
        if(number.length() > 9){
            return false;
        }

        for(int i = 0;i < number.length();i++){
            char c = number.charAt(i);
            if(c < '0' || c > '9'){
                return false;
            }
        }
        return true;
    }
}
