class Grandpa{
    public void display(){
        System.out.println("1 crore");

    }
    
}
class Papa extends Grandpa{}
class Xoro extends Papa {}
public class MultilevelExample {
    static void main (String[] args){
        Xoro x1=new Xoro();
        x1.display();
    
    }
}