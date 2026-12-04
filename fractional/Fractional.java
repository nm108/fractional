package fractional;

import java.math.BigInteger;
import java.util.List;

import factorization.Factorizator;

public class Fractional {
	private BigInteger numerator;
	private BigInteger denominator;
	
	public Fractional(final BigInteger numerator, final BigInteger denominator) {
		if (denominator.equals(BigInteger.ZERO)) {
			throw new RuntimeException();
		};
		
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
		if (denominator.equals(BigInteger.ZERO)) {
			throw new RuntimeException();
		};
		
		BigInteger d = denominator.multiply(f.denominator);  
		BigInteger n1 = denominator.multiply(f.numerator);
		BigInteger n2 = f.denominator.multiply(numerator);
		
		BigInteger num = n1.add(n2);
		
		Fractional result = new Fractional(num, d);
		result.reduce();
		
		return result;
	}
	
	public Fractional subtract(final Fractional f) {
		if (denominator.equals(BigInteger.ZERO)) {
			throw new RuntimeException();
		};		
		
		BigInteger d = denominator.multiply(f.denominator);  
		BigInteger n1 = f.denominator.multiply(numerator);
		BigInteger n2 = denominator.multiply(f.numerator);
		
		BigInteger num = n1.subtract(n2);
		
		Fractional result = new Fractional(num, d);
		result.reduce();
		
		return result;
	}
	
	public Fractional multiply(final Fractional f) {
		if (denominator.equals(BigInteger.ZERO)) {
			throw new RuntimeException();
		};		
		
		BigInteger n = numerator.multiply(f.numerator);
		BigInteger d = denominator.multiply(f.denominator);
		
		Fractional result = new Fractional(n,d);
		result.reduce();
		
		return result;
	}
	
	public Fractional divide(final Fractional f) {
		return multiply(new Fractional(f.denominator, f.numerator));
	}
	
	public Fractional power(final int exponent) {
		if (denominator.equals(BigInteger.ZERO)) {
			throw new RuntimeException();
		};		
		
		BigInteger n = numerator.pow(exponent);
		BigInteger d = denominator.pow(exponent);
		
		Fractional result = new Fractional(n,d);
		result.reduce();
		
		return result;
	}
	
	private void reduce() {
		if (denominator.equals(BigInteger.ZERO)) {
			throw new RuntimeException();
		};
		
		if (numerator.equals(BigInteger.ZERO)) {
			denominator = BigInteger.ONE;
			return;
		}
		
//		System.out.println("n: "+numerator+"; d: "+denominator);
		
		BigInteger multiplier = BigInteger.ONE;
		if (numerator.compareTo(BigInteger.ZERO) < 0) {
			multiplier = multiplier.multiply(new BigInteger("-1"));
		}
		if (denominator.compareTo(BigInteger.ZERO) < 0) {
			multiplier = multiplier.multiply(new BigInteger("-1"));
		}
				
		Factorizator fn = new Factorizator(numerator.abs());
		Factorizator fd = new Factorizator(denominator.abs());
				
		List<BigInteger> fndivisors = fn.getClonedDivisorsList();
		if (fndivisors.isEmpty()) {
			fndivisors.add(numerator.abs());
		}
		List<BigInteger> fddivisors = fd.getClonedDivisorsList();
		if (fddivisors.isEmpty()) {
			fddivisors.add(denominator.abs());
		}
		
		BigInteger newNumerator = BigInteger.ONE;
		BigInteger newDenominator = BigInteger.ONE;

//		System.out.println(fndivisors);
		
		while ((!fndivisors.isEmpty())  && (!fddivisors.isEmpty())) {
			BigInteger in = fndivisors.getFirst();
			BigInteger id = fddivisors.getFirst();
		
			if (in.equals(id)) {
//				System.out.println("equal: "+in);
				fndivisors.removeFirst();
				fddivisors.removeFirst();
			} else if (in.compareTo(id) < 0) {
//				System.out.println("in: "+in);
				newNumerator = newNumerator.multiply(in);
				in = fndivisors.removeFirst();
			} else {
//				System.out.println("id: "+id);
				newDenominator = newDenominator.multiply(id);
				id = fddivisors.removeFirst();
			}
		}
		
//		System.out.println(fndivisors);
		
		for (final BigInteger i : fndivisors) {
//			System.out.println("#1:"+i);
			newNumerator = newNumerator.multiply(i);
		}
		for (final BigInteger i : fddivisors) {
//			System.out.println("#2:"+i);
			newDenominator = newDenominator.multiply(i);
		}
		
//		System.out.println("multiplier="+multiplier);
		
//		System.out.println(toString());
		
		numerator = newNumerator;
		numerator = numerator.multiply(multiplier);
		denominator = newDenominator;
		
	}
	
	
	public String toString() {
		return "n="+numerator+" d="+denominator;
	}
	
	public static void main(String[] args) {
		Fractional f1 = new Fractional(new BigInteger("1"), new BigInteger("6"));
		Fractional f2 = new Fractional(new BigInteger("2"), new BigInteger("4"));
		Fractional f3 = new Fractional(new BigInteger("4"), new BigInteger("3")); 
		System.out.println("f1: "+f1+";\nf2: "+f2+";\nf3: "+f3);
		Fractional fa1 = f1.subtract(f2);
		Fractional fa2 = fa1.divide(f3);
		Fractional fa3 = fa2.power(2);
		System.out.println("fa1: "+fa1+";\nfa2: "+fa2+";\nfa3: "+fa3);
	}
	
}
