package Coding_Qus;

public class primeNum {

	public static void main(String[] args) {
	 
		/*
		int num =59;
		boolean isprime = true;
		
		for(int i=2;i<=Math.sqrt(num);i++) { //math.sqrt(sq root)
			if(num % i ==0) {
				isprime = false;
				break;
				
			}
		}
		System.out.println(isprime ? "Prime num" : "Not a Prime num");//(condition? "if cond true" : "if cond false")
		*/

		
		
		// wana check 2-75 how many num are prime 
		int count=0;
		for(int num=2; num<=75;num++) {
			boolean isprime = true;
			for(int i=2;i<num;i++) {
			
				if(num%i==0) {
					isprime = false;
					break;
				}
				
			}
			if(isprime) {
				count++;
				System.out.println(num+" ");
				
			}
			
		}
		System.out.println("Total count : "+count);
		
	}
}
