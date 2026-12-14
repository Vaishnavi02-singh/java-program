class dp
{
void fun1()
{
System.out.println("hello fun1");
}
void fun1(int x)
{
System.out.println("hello fun2");
System.out.println(x);

}
void fun1(int p , int q)
{
System.out.println("hello fun3");
System.out.println(p);
System.out.println(q); 
}
}
class cons
{
public static void main(String args[])
{
dp d=new dp();
d.fun1(4,6);
d.fun1(5);






}
}