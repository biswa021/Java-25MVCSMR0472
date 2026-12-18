package Week4;

class mahadev{
    int asset(){
        return 50000;
    }
}

class Manthan extends mahadev{
    int asset(){
        return 600000;
    }
}

public class AssetEx {
    public static void main(String[] args) {

        mahadev obj = new mahadev();
        System.out.println(obj.asset());

        Manthan obj1 = new Manthan();
        System.out.println(obj1.asset());

    }
}
