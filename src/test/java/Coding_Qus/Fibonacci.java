package Coding_Qus;

public class Fibonacci {

	public static void main(String[] args) {
		int a=0;
		int b=1;
		for(int i=1;i<=10;i++) {
			int next = a+b;
			a=b;
			b=next;
			System.out.println(a+" ");
		}

	}

}
