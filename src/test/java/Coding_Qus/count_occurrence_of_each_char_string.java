package Coding_Qus;

public class count_occurrence_of_each_char_string {

	public static void main(String[] args) {
		String str = "jineeth";
		int[] count = new int[256];//"256"cover all assci values
		
		for(int i=0;i<=str.length()-1;i++) {
			count[str.charAt(i)]++;
		}
		for(int i=0;i<=str.length()-1;i++) {
			if(count[str.charAt(i)]!=0) {
				System.out.println(str.charAt(i)+ "---> "+ count[str.charAt(i)]);
				count[str.charAt(i)]=0;
			}
		}

	}

}
