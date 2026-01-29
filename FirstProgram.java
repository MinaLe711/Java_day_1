
/**
 * This program calculates how many candy bars, gumbals we can get with our coupons.
 *
 * @My Tu Le
 * @29 Jan. 2026
 */
public class FirstProgram
{
    public static void main(String[] args)
    {
        //step 1: assign a value to the coupons variable.
        int coupons = 78;
        System.out.println("The total number of coupons you have is: " + coupons);
        
        //step 2:
        int numCandyBars = coupons / 10;
        System.out.println("You can get " + numCandyBars + " candy bars.");
        
        //step 3:
        coupons = coupons % 10;
        
        //step 4:
        int numGumballs = coupons / 3;
        System.out.println("You can get " + numGumballs + " gumballs.");
        
        //step 5:
        coupons = coupons % 3;
        System.out.println("Your remaining number of coupons will be: " + coupons);
        
    }
}