class birds{
    void fly(){
        System.out.println("birds can fly");
    }
}
class sparrow extends birds{
    void eat(){
        System.out.println("sparrow can fly");
    }
}
class crow extends birds{
    void eat(){
        System.out.println("crow can fly");
    }
}
class inheritance{
    public static void main(String[] args) {
       crow obj=new crow();
       obj.fly();
    }
}
