package Week4;

class Mom {
    int height(){
        return 8;
    }

}

class Sister extends Mom {

}

class Brother extends Mom {

}

public class HierarEx {
    public static void main(String[] args) {
        Sister obj = new Sister();
        obj.height();
        System.out.println(obj.height());
        Brother obj1 = new Brother();
        System.out.println(obj1.height());

    }
}