package fractional;

import java.math.BigInteger;

public class FractionalEntryPoint {

	// entry point.
	public static void main(String[] args) {
			Fractional f1 = new Fractional(new BigInteger("1"), new BigInteger(""+3));
			Fractional f2 = new Fractional(new BigInteger("3"), new BigInteger("1"));
			Fractional f3 = new Fractional(new BigInteger("4"), new BigInteger("-3"));
			Fractional f4 = new Fractional(new BigInteger("9"), new BigInteger("3"));
			System.out.println("f1: "+f1+";\nf2: "+f2+";\nf3: "+f3+";\nf4: "+f4);
			Fractional fa1 = f1.multiply(f2);
			Fractional fa2 = fa1.divide(f3);
			Fractional fa3 = fa2.power(4);
			Fractional fa4 = fa3.subtract(f4);
			
			System.out.println("fa1: "+fa1+";\nfa2: "+fa2+";\nfa3: "+fa3+";\nfa4: "+fa4);
			
			double d = (double)1 / (double) 3;
			Fractional fd = new Fractional(BigInteger.ONE, new BigInteger(""+3));
			
			double dresult = 1;
			Fractional fresult = new Fractional(BigInteger.ONE, BigInteger.ONE);
			
			
			// let's check if we avoid error accumulation
			for (int i=0; i<12; i++) {
				dresult = dresult * d;
				fresult = fresult.multiply(fd);
//				System.out.println("for i = "+i);	
//				System.out.println(" result for operations on double values     = "+dresult);
//				System.out.println(" result for operations on fractional values = "+fresult.doubleValue());
			}
			
			System.out.println("result for operations on double values     = "+dresult);
			System.out.println("result for operations on fractional values = "+fresult.doubleValue());
			System.out.println(" fractional values: "+fresult);
	}
}
