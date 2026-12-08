package fractional;

import java.math.BigInteger;

public class FractionalEntryPoint {

	

	// entry point.
	public static void main(String[] args) {
			Fractional f1 = new Fractional(new BigInteger("1"), new BigInteger(""+3));
			Fractional f2 = new Fractional(new BigInteger("3"), new BigInteger("1"));
			Fractional f3 = new Fractional(new BigInteger("4"), new BigInteger("-3"));
			Fractional f4 = new Fractional(new BigInteger("9"), new BigInteger("3")).negate();
			System.out.println("f1: "+f1+";\nf2: "+f2+";\nf3: "+f3+";\nf4: "+f4);
			Fractional fa1 = f1.multiply(f2);
			Fractional fa2 = fa1.divide(f3);
			Fractional fa3 = fa2.power(4);
			Fractional fa4 = fa3.subtract(f4);
			
			System.out.println("fa1: f1*f2 =    "+fa1+";\nfa2: fa1 / f3 = "+fa2+";\nfa3: fa2^4 =    "+fa3+";\nfa4: fa3-f4 =   "+fa4);
			
			// let's check if we avoid error accumulation
			final int ITERATIONS = 12;
			
			System.out.println("--");
			System.out.println("let's check if we avoid error accumulation by using Fractional datatype");
			System.out.println("first, we'll divide initial value of 1 by 3, "+ITERATIONS+" times");
			System.out.println("then we'll multiply result value by 3, "+ITERATIONS+" times");
			System.out.println("final result value after both steps should be: 1");
			System.out.println();
			
			
			final double dthree = (double) 3;
			final Fractional fthree = new Fractional(new BigInteger(""+3), BigInteger.ONE);
			
			double dresult = 1;
			Fractional fresult = new Fractional(BigInteger.ONE);
			
			for (int i=0; i<ITERATIONS; i++) {
				dresult = dresult / dthree;
				fresult = fresult.divide(fthree);
			}
			
			for (int i=0; i<ITERATIONS; i++) {
				dresult = dresult * dthree;
				fresult = fresult.multiply(fthree);
			}
			
			System.out.println("result for operations on double values     = "+dresult);
			System.out.println("result for operations on fractional values = "+fresult.doubleValue());
			System.out.println(" fractional values: "+fresult);
			
			System.out.println();
			System.out.println("try changing iterations constant to 1000 ... ;)");
			
	}
}
