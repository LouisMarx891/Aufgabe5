package h1;

public class H1_main {

	public static void main(String[] args) {
		int[] myArray = {5, 16, 32, 187};
		
		
	      for (int i = 0; i < myArray.length / 2; i++) {
	            int temp = myArray[i];
	            myArray[i] = myArray[myArray.length - 1 - i];
	            myArray[myArray.length - 1 - i] = temp;
	        }

	  
	        for (int i = 0; i < myArray.length; i++) {
	            System.out.print(myArray[i] + " ");
	        }

	}

}
