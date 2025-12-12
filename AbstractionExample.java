abstract class Abstraction{
    public void show(){
        System.out.println("This is abstraction by abstract");

    }
    public abstract void display();

}
class Example extends Abstraction{
public void display(){
    System.out.println("Use of abstract Method");

}
}
public class AbstractionExample{
    public static void main(String[] args) {
        Example e1=new Example();
        e1.show();
        e1.display();
    }
}