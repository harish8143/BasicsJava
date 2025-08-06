package com.practice;

interface CocoCola{
	int count=1000;
	public void getsecreteFormula();
	public int getEmpCount();
}

class count implements CocoCola{
	public void getsecreteFormula() {
		System.out.println("You are the Secrete Formula");
	}

	@Override
	public int getEmpCount() {
		// TODO Auto-generated method stub
		System.out.println("This is The Employye Count of CocoCola"+count);
		return 1000;
		
	}
	
}

public class InterfacePractice4 {
	public static void main (String[]args)
	{
		CocoCola c=new count();
		c.getsecreteFormula();
		c.getEmpCount();
	}
}
