package ArrayListdemo3;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListdemo3 {

    //定义一个集合，存入三个用户对象，用户属性为：ID，username, password. 要求，定义一个方法，用id查找用户，如果有，返回true，否则返回false。
    public static void main(String[] args){
        ArrayList<Person> person = new ArrayList<>();
        Person p1 = new Person(123, "qwe", "qwe123");
        Person p2 = new Person(234, "asd", "asd234");
        Person p3 = new Person(345, "zxc", "zxc345");

        person.add(p1);
        person.add(p2);
        person.add(p3);

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入id用于查找用户：");
        int id = sc.nextInt();

        System.out.println(checkPerson(person, id));
    }

    public static boolean checkPerson(ArrayList<Person> person, int id){
        for(int i = 0;i < person.size();i++){
            if(person.get(i).getId() == id){
                return true;
            }
        }
        return false;
    }
}

