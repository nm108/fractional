package fractional;

import java.math.BigInteger;
import java.util.List;

import factorization.Factorizator;

public class Fractional {
	private BigInteger numerator;
	private BigInteger denominator;
	
	public Fractional(final BigInteger numerator, final BigInteger denominator) {
		this.numerator = numerator;
		this.denominator = denominator;
	}

	public BigInteger getNumerator() {
		return numerator;
	}

	public void setNumerator(BigInteger numerator) {
		this.numerator = numerator;
	}

	public BigInteger getDenominator() {
		return denominator;
	}

	public void setDenominator(BigInteger denominator) {
		this.denominator = denominator;
	}
	
	public Fractional add(final Fractional f) {
		BigInteger d = denominator.multiply(f.denominator);  
		BigInteger n1 = denominator.multiply(f.numerator);
		BigInteger n2 = f.denominator.multiply(numerator);
		
		BigInteger num = n1.add(n2);
		
		Fractional result = new Fractional(num, d);
		result.reduce();
		
		return result;
	}
	
	private void reduce() {
		Factorizator fn = new Factorizator(numerator);
		Factorizator fd = new Factorizator(denominator);
		
		List<BigInteger> fndivisors = fn.getClonedDivisorsList();
		List<BigInteger> fddivisors = fd.getClonedDivisorsList();
		
		BigInteger newNumerator = BigInteger.ONE;
		BigInteger newDenominator = BigInteger.ONE;
		
		while ((!fndivisors.isEmpty())  && (!fddivisors.isEmpty())) {
			BigInteger in = fndivisors.getFirst();
			BigInteger id = fddivisors.getFirst();
		
			if (in.equals(id)) {
				System.out.println("equal: "+in);
				fndivisors.removeFirst();
				fddivisors.removeFirst();
			} else if (in.compareTo(id) < 0) {
				System.out.println("in: "+in);
				newNumerator = newNumerator.multiply(in);				
				in = fndivisors.removeFirst();
			} else {
				System.out.println("id: "+id);
				newDenominator = newDenominator.multiply(id);
				id = fddivisors.removeFirst();				
			}
			System.out.println(" fnd="+fndivisors);
			System.out.println(" fdd="+fddivisors);
		}
		
		for (final BigInteger i : fndivisors) {
			System.out.println("i1="+i);
			newNumerator = newNumerator.multiply(i);
		}
		for (final BigInteger i : fddivisors) {
			System.out.println("i2="+i);
			newDenominator = newDenominator.multiply(i);
		}
		
		numerator = newNumerator;
		denominator = newDenominator;
	}
	
	
	public String toString() {
		return "n="+numerator+" d="+denominator;
	}
	
	public static void main(String[] args) {
		Fractional f1 = new Fractional(BigInteger.TWO, new BigInteger("36"));
		Fractional f2 = new Fractional(BigInteger.ONE, new BigInteger("7"));
		Fractional fa = f1.add(f2);
		fa = fa.add(f2);
		
		System.out.println("f1: "+f1+";\nf2: "+f2+";\nfa: "+fa);
		
	}
	
}
