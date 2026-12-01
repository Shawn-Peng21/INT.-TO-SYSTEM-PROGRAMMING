public class Comprehensivedemo2 {
    public static void main(String[] args){

        //找质数，判断101-200有多少个质数，并输出所有质数
        getPrime();
    }

    public static void getPrime(){
        int count = 0;
        for(int i = 101;i <= 200;i++){
            boolean flag = true;
            for(int j = 2;j < i;j++){
                if(i % j == 0){
                    flag = false;
                    break;
                }
            }
            if(!flag){
                System.out.println(i + "不是质数");
            }
            if(flag){
                System.out.println(i + "是质数");
                count++;
            }
        }
        System.out.println("总共有" + count + "个质数");
    }
}
