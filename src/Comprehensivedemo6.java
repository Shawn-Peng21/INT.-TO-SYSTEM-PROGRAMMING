public class Comprehensivedemo6 {
    public static void main(String[] args){

        //数字加密：对于数字密码，例如2147，先得到每一位数，然后每位数加上5，再对10求余，最后将所有数字反转，得到新数
        int[] code = {2, 1, 4, 7};

        getNewCode(code);
    }

    public static void getNewCode(int[] code){
        int[] newCode = new int[code.length];
        for(int i = 0;i < code.length;i++){
            newCode[code.length - 1 - i] = (code[i] + 5) % 10;
        }

        for(int i = 0;i < newCode.length;i++){
            System.out.print(newCode[i]);
        }
    }
}
