import java.util.Scanner;

public class Stringdemo1 {

    //用户登录：已知正确的用户名和密码，用程序模拟用户登录，总共给三次机会，登录之后，给出相应提示

    public static void main(String[] args){
        boolean isSuccess = false;
        int time = 3;
        while(!isSuccess && time > 0){
            if(signIn(enterName(), enterCode())){
                isSuccess = true;
            }else{
                System.out.println("输入错误，请再试一次");
                time--;
            }
        }
        if(time == 0){
            System.out.println("多次登录失败，无法登录");
        }
    }

    public static boolean signIn(String name, String code){
        String oname = "pzx";
        String ocode = "pzx20051221";
        if(name.equals(oname) && code.equals(ocode)){
            //System.out.println("登录成功");
            return true;
        }
        //System.out.println("多次登录失败，无法登录");
        return false;
    }

    public static String enterName() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名：");
        String n = sc.next();
        return n;
    }

    public static String enterCode(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入密码：");
        String c = sc.next();
        return c;
    }
}
