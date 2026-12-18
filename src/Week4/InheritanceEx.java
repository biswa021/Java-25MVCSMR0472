package Week4;

/*
Inheritance :

acquiring properties & methods from 1 class to another class

total 5 :
single
multi level
Hierarchial

java doesnot support multi level and hybrid
 */


class manthandad{

    int height(){
        return 6;
    }

}

class manthan extends manthandad{
    int height(){
        return 7;
    }


}

public class InheritanceEx {
    public static void main(String[] args) {

        manthan obj = new manthan();
        System.out.println(obj.height());
    }
}
