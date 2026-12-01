public class Constructordemo3 {

    /*定义数组存储3部手机对象
        手机的属性：品牌，价格，颜色
        要求，计算出三部手机的平均价格
     */

     public static class phone {
         private String brand;
         private int price;
         private char color;

         public phone() {
         }

         public phone(String brand, int price, char color) {
             this.brand = brand;
             this.price = price;
             this.color = color;
         }

         public String getBrand() {
             return brand;
         }

         public void setBrand(String brand) {
             this.brand = brand;
         }

         public int getPrice() {
             return price;
         }

         public void setPrice(int price) {
             this.price = price;
         }

         public char getColor() {
             return color;
         }

         public void setColor(char color) {
             this.color = color;
         }


        public static void main(String[] args){
            phone[] arr = new phone[3];

            phone phone1 = new phone("苹果", 8999, '橙');
            phone phone2 = new phone("华为", 5999, '白');
            phone phone3 = new phone("小米", 3999,'黑');

            arr[0] = phone1;
            arr[1] = phone2;
            arr[2] = phone3;

            int sum = 0;
            for(int i = 0;i < arr.length;i++){
                phone phone = arr[i];
                sum = sum + phone.getPrice();
            }

            int avar = sum / arr.length;
        }
    }
}
