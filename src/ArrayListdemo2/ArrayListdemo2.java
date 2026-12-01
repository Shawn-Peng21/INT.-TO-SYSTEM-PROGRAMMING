package ArrayListdemo2;

import java.util.ArrayList;

public class ArrayListdemo2 {

    //定义一个集合，添加一些学生对象，并进行遍历。学生类的属性为：姓名，年龄
    public static void main(String[] args){
        Student2 s1 = new Student2("pzx", 20);
        Student2 s2 = new Student2("xxx", 21);

        ArrayList<Student2> student = new ArrayList<>();
        student.add(s1);
        student.add(s2);

        for(int i = 0;i < student.size();i++){
            System.out.println(student.get(i).getName());
            System.out.println(student.get(i).getAge());
        }
    }
}

