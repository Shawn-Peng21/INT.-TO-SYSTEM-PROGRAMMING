import java.util.ArrayList;

public class ArrayListdemo1 {

    //定义一个集合，添加字符串，并遍历

    public static void main(String[] args){
        ArrayList<String> list = new ArrayList<>();
        list.add("p");
        list.add("z");
        list.add("x");

        System.out.print("[");
        for(int i = 0;i < list.size();i++){
            if(i == list.size() - 1){
                System.out.print(list.get(i));
            }else{
                System.out.print(list.get(i) + ", ");
            }
        }
        System.out.print("]");
    }
}
