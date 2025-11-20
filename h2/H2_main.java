package h2;

public class H2_main {

    public static void main(String[] args) {

        int n = 18767;        
        int digits = 0;        
        int[] a = new int[9];  

      
        if (n == 0) {
            digits = 1; 
        } else {
            int temp = n;
            while (temp > 0) {
                digits++;
                temp /= 10;
            }
        }

       
        int index = 8;  
        int temp = n;

        if (n == 0) {
            a[8] = 0; 
        } else {
            while (temp > 0) {
                a[index] = temp % 10; 
                temp /= 10;
                index--;
            }
        }
        
        System.out.println("digits = " + digits);

        for (int value : a) {
            System.out.print(value + " ");
        }
    }
}

