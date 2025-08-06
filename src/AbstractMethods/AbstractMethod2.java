package AbstractMethods;

abstract class cococola{
	String name;
	int year;
	int empCount=10000;
	int revenue;
	public abstract void getSecretFormula();
	public void getEmpCount() {
		System.out.println(empCount);
	}
}
class secureValut extends cococola{
	public void getSecretFormula() {
		System.out.println("The is the Secret Data Which is stored in a child Class");
	}
}

public  class AbstractMethod2 {
	public static void main (String[]args) {
		secureValut sv= new secureValut();
		sv.getEmpCount();
		sv.getSecretFormula();
	}
	
}


