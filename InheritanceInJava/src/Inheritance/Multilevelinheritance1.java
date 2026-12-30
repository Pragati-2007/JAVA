package Inheritance;
class A{
	int one=1;
}
class B extends A{
	int two=2;
}
class c extends B{
	int three=3;
}

public class Multilevelinheritance1 {

	public static void main(String[] args) {
		c obj1=new c();
		System.out.println(obj1.three);

	}

}
