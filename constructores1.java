class cs{
    cs(){
        System.out.println("constructor called");
    }
}
class cs{
 cs (int a){
    System.out.println("parameterized constructor called with value: " + a);
}
}
public class constructores1 {
    public static void main(String[] args) {
        
        cs obj2=new cs(10);
    }
}