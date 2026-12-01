public class Comprehensivedemo10 {
    public static void main(String[] args){

        /* 二维数组: 静态初始化： int[][] arr = {{11, 22}, {33, 44}}
                    二维数组遍历：先得到一维数组，再遍历一维数组获取元素
         */

        int[][] arr = new int[][]{{1, 2}, {3, 4, 5}};

        //二维数组遍历
        for(int i = 0;i < arr.length;i++){
            for(int j = 0;j < arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        //动态初始化
        int[][] arr2 = new int[3][5];

    }
}
