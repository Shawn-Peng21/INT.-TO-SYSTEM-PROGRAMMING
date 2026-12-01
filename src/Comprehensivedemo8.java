import java.util.Random;

public class Comprehensivedemo8 {
    public static void main(String[] args){

        //抢红包：分别有{2，588，888，1000，10000}奖项，打印出每个奖项，奖项出现的顺序要随机且不重复

        int[] price = {2, 588, 888, 1000, 10000};
        getPrice(price);
    }

    public static void getPrice(int[] price){
        Random r = new Random();

        int[] contain = new int[price.length];
        for(int i = 0;i < price.length;) {
            int priceIndex = r.nextInt(price.length);;
            boolean flag = isExist(contain, price[priceIndex]);
                    if(flag == false){
                        contain[i] = price[priceIndex];
                        i++;
                    }
        }


        for(int i = 0;i < contain.length;i++){
            System.out.println(contain[i] + "元的奖金被抽出");
        }
    }

    public static boolean isExist(int[] contain, int price){
        for (int i = 0; i < contain.length; i++) {
            if(contain[i] == price){
                return true;
            }
        }
        return false;
    }
}
