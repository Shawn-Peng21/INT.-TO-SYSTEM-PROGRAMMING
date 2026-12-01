public class Comprehensivedemo7 {
    public static void main(String[] args){

        //根据Comprehensive demo6， 把密码解密出来

        int[] code = {2, 9, 6, 7};
        getPremitive(code);
    }

    public static void getPremitive(int[] code){
        int[] premitive = new int[code.length];
        for(int i = 0;i < code.length;i++){
            if(code[i] >= 0 && code[i] <= 5){
                premitive[code.length - 1 - i] = code[i] + 5;
            }else if(code[i] > 5 && code[i] <= 9){
                premitive[code.length - 1 - i] = code[i] - 5;
            }
        }

        for(int i = 0;i < premitive.length;i++){
            System.out.print(premitive[i]);
        }
    }
}
