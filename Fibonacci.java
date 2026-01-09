public class Fibonacci {
    public static void main(String[] args) {
        fib(5);   
    }

    static void fib(int n){
        int a = 0;   
        int b = 1;   
        int sum = 0;
        for(int i = 0; i < n; i++){
            System.out.println(sum); 
            sum = a + b;             
            a = b;                  
            b = sum;                 
        }
    }
}

	