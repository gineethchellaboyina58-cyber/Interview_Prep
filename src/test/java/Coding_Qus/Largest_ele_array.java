package Coding_Qus;

public class Largest_ele_array {

	public static void main(String[] args) {
		/*int[] arr = {50,60,20,30,40,80}; //create array and add value
		int max=arr[0]; // take first position in a array and store it a var
		
		for(int i=0;i<=arr.length-1;i++) { // loop the array 
			if(arr[i]>max) { // compare array[i] and max var
				max=arr[i]; // updated max val
			}
			}
		System.out.println("Largest element in array: "+max);
		int secmax=arr[0];
		for(int i=0;i<=arr.length-1;i++) { // loop the array 
			if(arr[i]>secmax && arr[i]!=max) { // compare array[i] and max var
				secmax=arr[i]; // updated max val
			}
			}
		System.out.println("Second Largest element in array: "+secmax);
       */
		String[] arr = {"jin","heamnth","ramya"}; //create array and add value
		String max=arr[0]; // take first position in a array and store it a var
		
		for(int i=0;i<=arr.length-1;i++) { // loop the array 
			if(arr[i].length()>max.length()) { // compare array[i] and max var
				max=arr[i]; // updated max val
			}
			}
		System.out.println("Largest element in array: "+max);
		
	}

}
