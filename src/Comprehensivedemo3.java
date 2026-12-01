import java.util.Random;

public class Comprehensivedemo3 {
    public static void main(String[] args) {

        /*开发验证码：定义一个方法实现随机产生一个5位验证码
               要求；1.长度为5
                    2.前四位是大写字母或小写字母
                    3.最后一位是数字
         */
        System.out.println(generatingCode());

    }
        public static String generatingCode(){
            char[] arr = new char[52];
            for(int i = 0;i < arr.length;i++){
                if(i <= 25){
                    arr[i] = (char) (97 + i);
                }else {
                    arr[i] = (char) (65 + i - 26);
                }
            }

            String result = "";
            Random r = new Random();
            for(int j = 1;j <= 4;j++){
                int randomLetter = r.nextInt(arr.length);
                result = result + arr[randomLetter];
            }

            int randomIndex = r.nextInt(10);
            return result + randomIndex;
        }

}
