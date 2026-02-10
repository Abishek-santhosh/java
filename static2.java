class static1{
    void add(){
        int a=5;
        int b=10;
        System.out.println(a+b);
    }
}
class static2{
    public static void main(String[] args) {
        static1 obj=new static1();
        obj.add();
    }
}