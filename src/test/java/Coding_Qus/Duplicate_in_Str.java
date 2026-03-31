package Coding_Qus;

public class Duplicate_in_Str {

	public static void main(String[] args) {
		String str = "jineeth";
	    char[] ch =str.toCharArray();
	    for(int i=0;i<=ch.length-1;i++) {
	    	Boolean isDup = false;
	    	for(int j=i+1;j<=ch.length-1;j++) {
	    		if(ch[i]==ch[j]) {
	    			//System.out.println("Duplicate: "+ch[j]);
	    			isDup=true;
	    			break;
	    			
	    		}
	    	}
	    	if(isDup) {
	    		System.out.println("Duplicate: "+ch[i]);
	    	}
	    }
	}

}
