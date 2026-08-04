public class PrimeCalculator { 
    
    public static boolean isPrime(int n) { 

        if( n <= 2 ) {
            return false;
        }

        int fator = 2; 
        while(fator < n) {   
            if( n % fator == 0 ) {         
                return false;   
            }   fator++; 
        } 
        return true;    
    } 
    
    public static void main(String[] args) {     
        for(int i = 0; i<=50; i++) {       
            if( PrimeCalculator.isPrime(i) ) {         
                System.out.println(i);       
            }     
        }   
    } 
}