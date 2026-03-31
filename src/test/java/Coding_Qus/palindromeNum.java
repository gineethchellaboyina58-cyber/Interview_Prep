package Coding_Qus;

public class palindromeNum {

	public static void main(String[] args) {
		//palindrome for string
		/*
		String word = "madam";
		String rev_word="";
		
		for(int i=word.length()-1;i>=0;i--) {
			rev_word=rev_word+word.charAt(i);
		}
		System.out.println(rev_word.equals(word)? "palindrome string" : "Not a palindrome string");
      */
		
		int num = 1221;
		int original = num;
		int rev =0;
		
		while(num>0) {
			int rem = num%10; // get last number 
			rev = rev*10 + rem; // reverse the build
			num = num/10; // remove last number
			}
		if(original == rev) {
			System.out.println("Its a palindrome Number");
		}else {
			System.out.println("Not a polindrome number");
		}
	}

}
/*logic: 1-ittration while(121 >0){
 * int rem = 121 % 10 = 1
 * rev = 0*10+rem(1) = 1
 * num(121) = 121/10 = 12
 }
 
 2-ittration while(12>0){
 int rem = 12%10 = 2
 rev = 1*10 + 2 = 12
 num(12) = 12/10 = 1 
 }
 
 3-ittration while(1>0){
 int rem = 1%10 = 1 
 rev = 12*10 +1 = 121
 num(1) = 1/10 = 0
 }
 
 then ittration stops and rev ended with 121 it will equals to original num

*/
