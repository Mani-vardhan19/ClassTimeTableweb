package mani;
class data{
    int x=5;
private int p=10;
public int pb=20;
protected int pr=30;
}

class user extends data{
    void display(){
        System.out.println("default;"+x);
        System.out.println("private;"+p); // private not accessible
        System.out.println("public;"+pb);
        System.out.println("protected;"+pr);
    }
}
class test{
    public static void main(String[] args) {
        data d=new data();
        System.out.println("default;"+d.x);
        // System.out.println("private;"+d.p); // private not accessible
        System.out.println("public;"+d.pb);
        System.out.println("protected;"+d.pr);

        user u=new user();
        u.display();
    }
}