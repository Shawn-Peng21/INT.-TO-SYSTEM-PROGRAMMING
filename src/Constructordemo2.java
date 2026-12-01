public class Constructordemo2 {

    /*定义数组存储3个商品对象
        商品的属性：商品的id，名字，价格，库存。
        创建3个商品对象，并把商品对象存到数组里
     */

    public static class goods{
        private String id;
        private String name;
        private int price;
        private int store;

        public goods(){}

        public goods(String id, String name, int price, int store){
            this.id = id;
            this.name = name;
            this.price = price;
            this.store = store;
        }

        public String getId(){
            return id;
        }

        public void setId(String id){
            this.id = id;
        }

        public String getName(){
            return name;
        }

        public void setName(String name){
            this.name = name;
        }

        public int getPrice(){
            return price;
        }

        public void setPrice(int price){
            this.price = price;
        }

        public int getStore(){
            return store;
        }

        public void setStore(int store){
            this.store = store;
        }
    }

    public static void main(String[] args){
        goods g1 = new goods ("顺德", "双皮奶", 20, 1000);
        goods g2 = new goods ("云浮", "肠粉", 5, 1000);
        goods g3 = new goods ("汕头", "生腌", 100, 1000);

        goods[] arr = new goods[3];

        arr[0] = g1;
        arr[1] = g2;
        arr[2] = g3;
    }
}
