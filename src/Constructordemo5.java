public class Constructordemo5 {

    /*定义一个长度为3的数组，数组存储1-3名学生对象作为初始数据，学生对象的学号，姓名各不相同
      学生的属性：学号，姓名，年龄
      要求1：再次添加一个学生对象，并在添加时进行学号的唯一性判断
      要求2：添加完毕后，遍历所有学生对象
      要求3：通过id删除学生对象，如果存在则删除，若不存在，则删除失败
      要求4：删除完毕后，遍历所有学生对象
     */
    public static void main(String[] args){
        Student student1 = new Student(1221, "lsq", 19);
        Student student2 = new Student(1229, "pzx", 20);
        Student student3 = new Student(2129, "lsp", 5);

        Student[] student = new Student[3];
        student[0] = student1;
        student[1] = student2;
        student[2] = student3;

        Student student4 = new Student(1,"Max", 28);
        Student[] students = new Student[4];
        System.out.print("{");
        for(int i = 0;i < students.length;i++) {
            if(i < 3){
                students[i] = student[i];
                System.out.print("{" + students[i].getId() + ", " + students[i].getName() + ", " + students[i].getAge() + "}");
            }
            if(i == 3 && Student.compareId(student, student4)){
                students[i] = student4;
                System.out.print("{" + students[i].getId() + ", " + students[i].getName() + ", " + students[i].getAge() + "}");
            }
        }
        System.out.print("}");

    }
}

class Student{
    private int id;
    private String name;
    private int age;

    public Student(){}

    public Student(int id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public static boolean compareId(Student[] student, Student stu){
        for(int i = 0;i < student.length;i++){
            if(student[i].getId() == stu.getId()){
                return false;
            }
        }
        return true;
    }
}
