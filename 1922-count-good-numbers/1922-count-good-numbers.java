class Solution 
{
    static final long MOD = 1000000007;
    public int countGoodNumbers(long n) 
    {
        long even = (n + 1) / 2;
        long odd = n / 2;

        long a = power(5, even);
        long b = power(4, odd);

        return (int)((a * b) % MOD);
    }

    long power(long x, long n) 
    {
        // Base case
        if(n == 0) 
        {
            return 1;
        }
        // Calculate power of half exponent
        long half = power(x, n / 2);
        
        long result = (half * half) % MOD;

        // If exponent is odd
        if(n % 2 == 1) 
        {
            result = (result * x) % MOD;
        }
        return result;
    }
}