package iun.com.rays.Array;

public class TestNotes {
	public static void main(String[]args) {
		
		int amount = 2550;
		
		 int[] notes = {500, 100, 50, 20, 10, 10, };
		     int count = 0;
		      
		      for(int i = 0; i< notes.length; i++) {
		    	    count = amount / notes [i];
		    	    
		    	     if(count > 0) {
		    	    	 System.out.println(notes[i]+"="+count);
		    	    	 
		    	     }
		    	      amount = amount % notes [i];
		      }
	}

}
