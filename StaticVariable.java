class StaticVariable
{
 	int rollno;
	String name;
	
	static String clg="Aditya University";
	
	StaticVariable(int r,String n)
	{
		rollno=r;
		name=n;
	}
	void display()
	{
		System.out.println("roll no:"+rollno+"Name:"+name+"Campus:"+clg);
	}
	public static void main(String[] args)
	{
		StaticVariable sv1 = new StaticVariable(1,"Kavya");
		StaticVariable sv2 = new StaticVariable(2,"Ramya");
		sv1.display();
	}
}
 