class overload
{
	int a,b;
	void sum()
	{
		a=10;
		b=20;
		System.out.println(a+b);
	}
	void sum(int x)
{
	a=b=x;
	System.out.println(a+b);
}
void sum(int x,int y)
{
	a=x;
	b=y;
System.out.println(a+b);
}
}
class overloadDemo
{
	public static void main(String args[])
	{
		overload ob=new overload();
		ob.sum();
		ob.sum(11);
		ob.sum(4,5);
	}
}

