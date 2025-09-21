public class Polynomial {
	double [] coefficients;
	// No need to initalize arrays in java; we only need to declare it.
	// -------------------------------------------
	public Polynomial() {
		coefficients= new double[]{0};
	}
	public Polynomial(double[] x){
		coefficients = new double[x.length];
		for(int i=0; i<x.length; i++){
			coefficients[i]=x[i];
		}
	}
	public Polynomial add(Polynomial poly){
		double[] coeff;
		// how does array initialisation work?
		if(poly.coefficients.length>coefficients.length)
		{
			coeff= new double[poly.coefficients.length];
			// How does this work
			// Why does coeff not exist outside of this scope
			int size=coefficients.length;
			for(int i=0; i<size; i++)
			{
				coeff[i]=poly.coefficients[i]+coefficients[i];
			}
			for(int i=size; i<coeff.length; i++)
			{
				coeff[i]=poly.coefficients[i];
			}
		}else{
			coeff= new double[coefficients.length];
			int size=poly.coefficients.length;
			for(int i=0; i<size; i++)
			{
				coeff[i]=poly.coefficients[i]+coefficients[i];
			}
			for(int i=size; i<coeff.length; i++)
			{
				coeff[i]=coefficients[i];
			}
		}
		Polynomial result = new Polynomial(coeff);
		return result;
	}
	public double evaluate(double x){
		double result=0;
		for(int i=0; i<coefficients.length; i++){
			result= result + (coefficients[i]*(Math.pow(x,i)));
		}
		return result;
	}
	public boolean hasRoot(double x){
		if(evaluate(x)==0){
			return true;
		}
		return false;
	}
}
