package Coding_Qus;

public class armstrongNum {

	public static void main(String[] args) {
		int num = 135;
		int original = num;
		int sum = 0;
		
		while (num>0) {
			int rem = num%10; // get last num
			sum = sum +(rem*rem*rem);// add cubing in sum
            num = num/10; // remove last num
            }
	 
	boolean result = (original == sum);
	System.out.println(result? "Armstrong Num" : "Not a Armstrong");
	}
}
