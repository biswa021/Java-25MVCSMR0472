package Week4;

class GoogleAcount{
    int id;  //101
    String pwd; //

    public int getId() {
        return id;
    }

    public GoogleAcount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
}

public class GoogleEx {
    public static void main(String[] args) {
        GoogleAcount obj=new GoogleAcount(101,"1234");
        obj.setPwd("1111");
        System.out.println(obj.pwd);
    }
}
