//NO
class pst
{
public static void main(String args[])
{
try
{
Class<?> c=Class.forName("Test");
Object o=c.getDeclaredConstructor().newInstance();   
}
catch(InstantiationException e)
{
e.printStackTrace();
}
catch(IllegalAccessException e)
{
e.printStackTrace();
}
catch(ClassNotFoundException e)
{
e.printStackTrace();
}
catch(Exception e)
{
System.err.println("Error at"+e.getMessage());
}
}
}

