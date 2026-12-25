package il.ac.tau.cs.software1.polynomial;

import java.lang.reflect.Array;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private int degree;
	double[] typical_array = new double[degree + 1];

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays
	// only.

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.degree = 0;
		typical_array[0] = 0;

	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.typical_array = coefficients.clone();
		this.degree = this.getDegree();

	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = this.typical_array.length - 1; i > 0; i--) {
			if (this.typical_array[i] != 0) {
				this.typical_array = Arrays.copyOf(typical_array, i + 1);
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.degree) {
			return 0.0;
		} else {
			return this.typical_array[n];
		}
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > this.degree) {
			if (c == 0) {
				return;
			}
			this.typical_array = Arrays.copyOf(typical_array, n + 1);
			this.typical_array[n] = c;
			this.degree = n;
		} else if (n == this.degree && c == 0) {
			this.typical_array[n] = c;
			this.degree = this.getDegree();
			return;
		}
		this.typical_array[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int Maxdeg = Math.max((this.getDegree()), (polynomial.getDegree()));
		double[] toAdd = Arrays.copyOf(this.typical_array, Maxdeg + 1);
		for (int i = 0; i <= polynomial.degree; i++) {
			toAdd[i] = polynomial.getCoefficient(i) + this.getCoefficient(i);
		}
		return new Polynomial(toAdd);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] toMult = this.typical_array.clone();
		for (int i = 0; i <= this.getDegree(); i++) {
			toMult[i] *= a;
		}
		return new Polynomial(toMult);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		for (int i = 0; i < this.degree + 1; i++) {
			sum += Math.pow(x, i) * this.getCoefficient(i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] derivative = Arrays.copyOf(this.typical_array, this.degree);
		if (this.degree == 0) {
			return new Polynomial();
		}
		for (int i = 1; i <= this.degree; i++) {
			derivative[i - 1] = getCoefficient(i) * (i);
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial derePolynomialFirst = this.getFirstDerivation();
		Polynomial derePolynomialSecond = derePolynomialFirst.getFirstDerivation();
		if (derePolynomialFirst.computePolynomial(x) == 0 && derePolynomialSecond.computePolynomial(x) != 0) {
			return true;
		}
		return false;
	}
}
