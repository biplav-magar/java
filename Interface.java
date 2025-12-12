interface A{
    public void show ();

}
interface B{
    public void show ();

}
class C implements A,B{
    public void show()
    {

        System.out.println("Abstraction by interface");
    }
    public void display(){
        System.out.println("Simple example");
        
    }
}
public class Interface{
    public static void main(String[] args){
        C c1=new C();
        c1.display();
        c1.show();
    }
}
