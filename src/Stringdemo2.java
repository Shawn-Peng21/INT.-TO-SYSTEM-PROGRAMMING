import java.util.Scanner;

public class Stringdemo2 {

    //遍历字符串和统计字符个数

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        visitString(s);
        System.out.println(countupString(s));
        System.out.println(countlowString(s));
    }

    public static void visitString (String str){
        for(int i = 0;i < str.length();i++){
            char c = str.charAt(i);
            System.out.println(c);
        }
    }

    public static int countupString(String str){
        int countUpper = 0;
        for(int i = 0;i < str.length();i++){
            char c = str.charAt(i);
            if(c <= 90 && c >= 65){
                countUpper++;
            }
        }
        return countUpper;
    }

    public static int countlowString(String str){
        int countLower = 0;
        for(int i = 0;i < str.length();i++){
            char c = str.charAt(i);
            if(c <= 122 && c >= 97){
                countLower++;
            }
        }
        return countLower;
    }
}
