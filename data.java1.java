package mani;
class data{
    int x=5;
private int p=10;
public int pb=20;
protected int pr=30;
}

class user extends data{
public static void main(){
user obj = new user();
system.out.println("default";+obj.x);
system.out.println("public;+obj.pb");
system.out.println("protected;+obj.pr");}