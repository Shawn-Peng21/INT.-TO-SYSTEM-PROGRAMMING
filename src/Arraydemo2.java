import java.util.Random;

public class Arraydemo2 {
    public static void main(String[] args) {

        /*求和并统计个数：生成十个1-100的随机数存入数组
                        1.求出所有数据的和
                        2.求出所有数据的平均数
                        3.统计有多少个数据比平均数小
         */
        Random r = new Random();
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            int number = r.nextInt(100) + 1;
            arr[i] = number;
        }

        for(int i = 0;i < arr.length;i++){
            System.out.println(arr[i]);
        }

        //求和
        int sum = 0;
        for(int i = 0;i < arr.length;i++){
            sum = sum + arr[i];
        }
        System.out.println("sum = " + sum);

        //求平均数
        int average = 0;
        average = sum / arr.length;
        System.out.println("Average = " + average);

        //统计比平均值小个数
        int count = 0;
        for(int i = 0;i < arr.length;i++){
            if(arr[i] < average){
                count++;
            }
        }
        System.out.println("小于平均值有" + count + "个");
    }
}
