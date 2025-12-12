class Parent{
    public void display(){
        System.out.println("1 Crore");
    }
}
class Child extends Parent{

}
public class Inherit{
    public static void main(String[] args){
        Child c1=new Child ();
        c1.display();
    }
}