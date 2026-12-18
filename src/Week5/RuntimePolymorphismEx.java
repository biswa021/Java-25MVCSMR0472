package Week5;

class Parent{
    void prize(){
        System.out.println("Parent won");
    }
}
class Offspring extends Parent{

}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        Parent obj1 = new Parent();
//        Offspring obj2 = new Offspring();

        Parent obj = new Offspring();
    }
}

/*
Parent obj = new Offspring();
reference       actual output
 */

