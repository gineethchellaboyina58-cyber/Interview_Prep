package Coding_Qus;

public class swapping {

	public static void main(String[] args) {
		/*//with var
		int a=10;
		int b=20;
		int temp=a;
		
		a=b;
		b=temp;
		System.out.println("A: "+a);
		System.out.println("B: "+b);*/
     //without var
		int a=10;
		int b=20;
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("A: "+a);
		System.out.println("B: "+b);
		
		
	}

}
