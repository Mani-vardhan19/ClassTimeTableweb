abstract class abs
{
abstract void cal(double x);
}
class square extends abs{
 void cal(double x){
System.out.println("square"+(x*x));}}
class cube extends abs{
void cal(double x){
System.out.println("cube"+(x*x*x));
}}
class sqroot extends abs{
void cal(double x){
System.out.println("squreroot"+Math.sqrt(x));
}}
class abst{
public static void main(String args[]){
abs s;

square sq=new square();
cube c=new cube();
sqroot rt=new sqroot();
s=sq;
s=c;
s=rt;
s.cal(5);
System.out.println("squreroot");
s.cal(2);}
}