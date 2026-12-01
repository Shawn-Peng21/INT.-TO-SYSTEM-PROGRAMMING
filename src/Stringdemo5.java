import java.util.Scanner;

public class Stringdemo5 {

    //手机号屏蔽：13302899370 ---> 133****9370

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的手机号码：");
        String phone = sc.next();

        // 直接处理字符串，无需转换为数组
        System.out.println(transformNumber(phone));
    }

    public static String transformNumber(String phone){
        // 验证手机号长度
        if(phone.length() != 11){
            return "请输入正确的11位手机号码";
        }
        
        // 使用String的substring方法拼接
        String prefix = phone.substring(0, 3);  // 前3位
        String suffix = phone.substring(7);     // 后4位
        return prefix + "****" + suffix;        // 中间用****替换
    }

}