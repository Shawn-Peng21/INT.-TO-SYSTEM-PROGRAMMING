public class Comprehensivedemo5 {
    public static void main(String[] args){

        /*评委打分：在歌唱比赛中，有六名评委给选手打分，分数范围是【0-100】的整数。
                  选手最后的得分是：去掉最高分和最低分后，取4个评委的平均分
         */

        int[] arr = {40, 50, 60, 70, 80, 90};
        System.out.println(getScore(arr));
    }

    public static int getScore(int[] arr){
        int max = arr[0];
        for(int i = 0;i < arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }


        int min = arr[0];
        for(int i = 0;i < arr.length;i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }


        int[] arr2 = new int[4];
        for(int i = 0, j = 0;i < arr.length && j < arr2.length;i++){
            if(arr[i] == max){
                continue;
            }else if(arr[i] == min){
                continue;
            }
            arr2[j] = arr[i];
            j++;
        }

        int sum = 0;
        int average = 0;
        for(int i = 0;i < arr2.length;i++){
            sum = sum + arr2[i];
        }
        average = sum / arr2.length;
        return average;
    }
}
