class FinallyDemo{
	public static void main(String args[])
	{
	try{
	int a=10/0;
	}
	catch(ArithmeticException e)
	{
	System.out.println("Exception handled");
	}
	finally{
	 System.out.println("Finally block always excutes");
	}
}
}