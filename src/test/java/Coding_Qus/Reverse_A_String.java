package Coding_Qus;

public class Reverse_A_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "jineeth";
		String rev ="";
		for(int i=name.length()-1;i>=0;i--) {
			rev=rev+name.charAt(i);
			
		}
		System.out.println(rev);

	}

}
