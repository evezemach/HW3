package il.ac.tau.cs.software1.polynomial;


/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] poly;

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		poly = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		poly = new double[coefficients.length];
		for (int i=0 ; i<coefficients.length ; i++){
			poly[i]=coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i=this.poly.length-1 ; i>=0 ; i--){
			if (this.poly[i]!=0){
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
		if (n>=this.poly.length){
			return 0;
		}
		return this.poly[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n<this.poly.length){
			this.poly[n]=c;
		}
		else{
			double[] newPoly = new double[n+1];
			for (int i=this.poly.length-1 ; i>=0 ; i--){
				newPoly[i]=this.poly[i];
			}
			newPoly[n]=c;
			this.poly= newPoly;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int i=0;
		int n;
		if (polynomial.poly.length >this.poly.length){
			n = polynomial.poly.length;
		}
		else {
			n = this.poly.length;
		}
		double[] newPoly = new double[n];
		while (i<this.poly.length || i< polynomial.poly.length){
			newPoly[i]=getCoefficient(i)+polynomial.getCoefficient(i);
			i++;
		}
		return new Polynomial(newPoly);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newPoly = new double[poly.length];
		for (int i=0 ; i<poly.length ; i++){
			newPoly[i]=poly[i]*a;
		}
		return new Polynomial(newPoly);

	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		for (int i=0 ; i<poly.length ; i++){
			sum += poly[i]*(Math.pow(x,i));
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
		if (poly.length == 1){
			return new Polynomial();
		}
		double[] newPoly = new double[poly.length-1];
		for (int i=1 ; i<poly.length ; i++){
			newPoly[i-1]=i*poly[i];
		}
		return new Polynomial(newPoly);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		if (first.computePolynomial(x)==0 && second.computePolynomial(x)!=0){
			return true;
		}
		return false;
	}
}
