public class Constructordemo4 {

    //记录四个人的姓名，性别，年龄，爱好，并计算小于年龄平均值的个数

    public static class People{
        private String name;
        private char gender;
        private int age;
        private String hobby;

        public People(){}

        public People(String name, char gender, int age, String hobby){
            this.name = name;
            this.gender = gender;
            this.age = age;
            this.hobby = hobby;
        }

        public String getName(){
            return name;
        }

        public void setName(String name){
            this.name = name;
        }

        public char getGender(){
            return gender;
        }

        public void setGender(char gender){
            this.gender = gender;
        }

        public int getAge(){
            return age;
        }

        public void setAge(int age){
            this.age = age;
        }

        public String getHobby(){
            return hobby;
        }

        public void setHobby(String hobby){
            this.hobby = hobby;
        }

        public static int countAverage(int[] arr){
            int count = 0;
            int sum = 0;
            for(int i = 0;i < arr.length;i++){
                sum = sum + arr[i];
            }
            int avar = sum / arr.length;
            for(int i = 0;i < arr.length;i++){
                if(arr[i] < avar){
                    count++;
                }
            }
            return count;
        }
    }

    public static void main(String[] args){
        People p1 = new People("wjh", '男', 19, "篮球");
        People p2 = new People("wxr", '男', 20, "篮球");
        People p3 = new People("cz", '男', 40, "骑行");
        People p4 = new People("mbp", '男', 26, "足球");

        int[] arr = new int[4];
        arr[0] = p1.getAge();
        arr[1] = p2.getAge();
        arr[2] = p3.getAge();
        arr[3] = p4.getAge();

        int result = People.countAverage(arr);
        System.out.println(result);
    }
}
