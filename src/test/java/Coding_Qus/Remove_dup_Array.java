package Coding_Qus;

import java.util.LinkedHashSet;
import java.util.Set;

public class Remove_dup_Array {

	public static void main(String[] args) {
		/*int[] arry = {12,20,12,30,22,22,26,30};
		
	   Set<Integer> set =new LinkedHashSet<>();
	   
	   for(int num :arry) {
		   set.add(num);
		   
	   }
	   System.out.println(set);
	   
	   */
		
		String[] array = {"Jin","Ramya","Jin","Jiya","Ramya"};
		
		
	Set<String>	set=new LinkedHashSet<>();
	for(String name : array) {
		set.add(name);
	}
	System.out.println(set);

	}

}
