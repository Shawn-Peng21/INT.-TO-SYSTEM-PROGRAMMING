package StudentSystem;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;
import java.util.List;

public class App {
    public static void main() {
        ArrayList<User> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请选择操作：1.登录 2.注册 3.忘记密码");
            String choose = sc.next();

            switch (choose) {
                case "1" -> login(list);
                case "2" -> register(list);
                case "3" -> forgetPassword(list);
                case "4" -> {
                    System.out.println("谢谢使用，再见");
                    System.exit(0);
                }
                default -> System.out.println("没有这个选项");
            }
        }
    }

    private static void forgetPassword(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String username = sc.next();
        boolean flag = contains(list, username);
        if(!flag){
            System.out.println("当前用户" + username + "未注册，请先注册");
            return;
        }

        //键盘录入身份证号码和手机号码
        System.out.println("请输入身份证号码");
        String personID = sc.next();
        System.out.println("请输入手机号码");
        String phoneNumber = sc.next();

        //需要把用户对象先通过索引提取出来
        int index = findIndex(list, username);
        User user = list.get(index);
        //比较用户对象中的身份证号码和手机号码是否相同
        if(!(user.getPersonID().equalsIgnoreCase(personID) && user.getPhoneNumber().equals(phoneNumber))){
            System.out.println("身份证号码或手机号码输入有误，不能修改密码");
            return;
        }

        //当代码执行到这里，表示所有数据全部验证成功，直接修改即可
        String password;
        while(true) {
            System.out.println("请输入密码");
            password = sc.next();
            System.out.println("请再次输入密码");
            String againPassword = sc.next();

            if (password.equals(againPassword)) {
                System.out.println("两次密码输入一致");
                break;
            } else {
                System.out.println("两次密码不一致，请重新输入");
            }
        }

        user.setPassword(password);
        System.out.println("密码修改成功");
    }

    private static int findIndex(ArrayList<User> list, String username) {
        for(int i = 0;i < list.size();i++){
            User user = list.get(i);
            if(user.getUsername().equals(username)){
                return i;
            }
        }
        return -1;
    }

    private static void register(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        //键盘录入用户名
        String username;
        while(true) {
            System.out.println("请输入用户名：");
            username = sc.next();
            //开发细节：先验证格式是否正确，再验证是否唯一

            boolean flag1 = checkUsername(username);
            if (!flag1) {
                System.out.println("用户名格式不满足条件，需要重新输入");
                continue;
            }

            boolean flag2 = contains(list, username);
            if(flag2){
                System.out.println("用户名" + username + "已存在，请重新输入");
            }else{
                System.out.println("用户名" + username + "可用");
                break;
            }
        }

        //键盘录入密码
        String password;
        while(true){
            System.out.println("请输入要注册的密码：");
            password = sc.next();
            System.out.println("请再次输入要注册的密码：");
            String againPassword = sc.next();
            if(!againPassword.equals(password)){
                System.out.println("两次密码输入不一致，请重新输入");
                continue;
            }else{
                System.out.println("两次密码一致，请继续输入其他内容");
                break;
            }
        }

        //键盘录入身份证
        String personID;
        while(true) {
            System.out.println("请输入身份证号码：");
            personID = sc.next();
            boolean flag = checkPersonID(personID);
            if (flag) {
                System.out.println("身份证号码满足要求");
                break;
            }else{
                System.out.println("身份证号码不满足要求，请重新输入");
            }
        }

        //键盘录入手机号码
        String phoneNumber;
        while(true) {
            System.out.println("请输入手机号码：");
            phoneNumber = sc.next();
            boolean flag = checkPhoneNumber(phoneNumber);
            if (flag) {
                System.out.println("手机号码格式正确");
                break;
            } else {
                System.out.println("手机号码格式错误，请重新输入");
            }
        }

        User u = new User(username, password, personID, phoneNumber);
        list.add(u);
        System.out.println("注册成功");

        printList(list);
    }

    private static void printList(ArrayList<User> list) {
        for (int i = 0; i < list.size(); i++) {
            User user = list.get(i);
            System.out.println(user.getUsername() + ", " + user.getPassword() + ", " + user.getPersonID() + ", " + user.getPhoneNumber());
        }
    }

    private static boolean checkPhoneNumber(String phoneNumber) {
        //长度为11位，不能以0开头，必须都是数字
        if(phoneNumber.length() != 11){
            return false;
        }

        if(phoneNumber.startsWith("0")){
            return false;
        }

        for(int i = 0;i < phoneNumber.length();i++){
            char c = phoneNumber.charAt(i);
            if(!(c >= '0' && c <= '9')){
                return false;
            }
        }
        return true;
    }

    private static boolean checkPersonID(String personID) {
        //长度为18位，不能以0开头，前17位都是数字，最后一位可以是数字，也可以是大写X或小写x
        if(personID.length() != 18){
            return false;
        }

        if(personID.startsWith("0")){
            return false;
        }

        for(int i = 0;i < personID.length() - 1;i++){
            char c = personID.charAt(i);
            if(!(c >= '0' && c <= '9')){
                return false;
            }
        }
        char endChar = personID.charAt(personID.length() - 1);
        if((endChar >= '0' && endChar <= '9') || (endChar == 'x') || (endChar == 'X')){
            return true;
        }else{
            return false;
        }
    }

    private static boolean contains(ArrayList<User> list, String username) {
        for(int i = 0;i < list.size();i++){
            User user = list.get(i);
            String rightUsername = user.getUsername();
            if(rightUsername.equals(username)){
                return true;
            }
        }
        return false;
    }

    private static boolean checkUsername(String username) {
        //用户名长度必须在3-15位之间
        int len = username.length();
        if(len < 3 || len > 15){
            return false;
        }
        //只能是字母加数字的组合，但是不能是纯数字
        for(int i = 0;i < username.length();i++){
            char c = username.charAt(i);
            if(!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9'))){
                return false;
            }
        }

        int count = 0;
        for(int i = 0;i < username.length();i++){
            char c = username.charAt(i);
            if((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')){
                count++;
                break;
            }
        }
        return count > 0;
    }

    private static void login(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i < 3;i++) {
            System.out.println("请输入用户名：");
            String username = sc.next();
            boolean flag = contains(list, username);
            if (!flag) {
                System.out.println("用户名" + username + "未注册，请先注册再登录");
                return;
            }

            System.out.println("请输入密码：");
            String password = sc.next();

            while (true) {
                String rightCode = getCode();
                System.out.println(rightCode);
                System.out.println("请输入验证码：");
                String code = sc.next();
                if (code.equalsIgnoreCase(rightCode)) {
                    System.out.println("验证码正确");
                    break;
                } else {
                    System.out.println("验证码错误");
                }
            }

            //验证用户名和密码是否正确
            User userInfo = new User(username, password, null, null);
            boolean result = checkUserInfo(list, userInfo);
            if (result) {
                System.out.println("登录成功，可以使用学生管理系统");
                break;
            } else {
                System.out.println("登录失败，用户名或密码错误");
                if(i == 2){
                    System.out.println("次数用尽，当前帐号" + username + "被锁定");
                    return;
                }else{
                    System.out.println("用户名或密码错误，还剩下" + (2-i) + "次机会");
                }
            }
        }
    }

    private static boolean checkUserInfo(List<User> list, User userInfo) {
        for(int i = 0;i < list.size();i++){
            if(list.get(i).getUsername().equals(userInfo.getUsername()) && list.get(i).getPassword().equals(userInfo.getPassword())){
                return true;
            }
        }
        return false;
    }

    private static String getCode(){
        //创建一个集合装所有的大写字母和小写字母
        ArrayList<Character> list = new ArrayList<>();
        for(int i = 0;i < 26;i++){
            list.add((char)('a' + i));
            list.add((char)('A' + i));
        }

        StringBuilder sb = new StringBuilder();
        //随机抽取四个字符
        Random r = new Random();
        for(int i = 0;i < 4;i++){
            int index = r.nextInt(list.size());
            char c = list.get(index);
            sb.append(c);
        }

        //把数字添加到末尾
        int number = r.nextInt(10);
        sb.append(number);

        //如果我们要修改字符串的内容
        //先把字符串变成字符数组，在数组中修改，然后再创建一个新的字符串
        char[] arr = sb.toString().toCharArray();
        //拿着最后一个索引，跟随机索引进行交换
        int randomIndex = r.nextInt(arr.length);
        //最大索引指向的元素，跟随机索引进行交换
        char temp = arr[randomIndex];
        arr[randomIndex] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;
        return new String(arr);
    }
}
