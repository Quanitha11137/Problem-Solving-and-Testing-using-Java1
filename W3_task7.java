class UserMainCode
{
    public int NthPrime(int input1)
    {
        int count = 0;
        int num = 1;

        while (count < input1) {
            num++;
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {
                for (int i = 2; i <= Math.sqrt(num); i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                count++;
            }
        }
        return num;
    }
}
