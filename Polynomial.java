import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File; 
import java.io.FileNotFoundException; 
import java.util.ArrayList; 
import java.util.Scanner;  
public class Polynomial {
	double [] coefficients;
	int [] exponents;
	// No need to initalize arrays in java; we only need to declare it.
	// -------------------------------------------
	public Polynomial() {
		coefficients= new double[]{0};
		exponents= new int[]{0};
	}
	public Polynomial(double[] x,int[] y){
		coefficients = new double[x.length];
		for(int i=0; i<x.length; i++){
			coefficients[i]=x[i];
		}
		exponents = new int[y.length];
		for(int i=0; i<y.length; i++){
			exponents[i]=y[i];
		}
	}
	public Polynomial(File polyFile) throws FileNotFoundException {
    ArrayList<Double> coeffsList = new ArrayList<>();
    ArrayList<Integer> exponsList = new ArrayList<>();
    try (Scanner scanner = new Scanner(polyFile)) {
			if (!scanner.hasNextLine()) {
				this.coefficients = new double[]{0};
				this.exponents = new int[]{0};
				return;
			}

		String polyString = scanner.nextLine();

			String[] termStrings = polyString.split("(?=[+-])");

			for (String termStr : termStrings) {
					if (termStr.isEmpty() || termStr.equals("+")) continue;

					double coefficient;
					int exponent;

					if (!termStr.contains("x")) {
							coefficient = Double.parseDouble(termStr);
							exponent = 0;
					}
					else {
							String[] parts = termStr.split("x");

							if (parts.length == 0 || parts[0].equals("+")) {
									coefficient = 1.0;
							} else if (parts[0].equals("-")) {
									coefficient = -1.0;
							} else {
									coefficient = Double.parseDouble(parts[0]);
							}
							if (parts.length < 2 || parts[1].isEmpty()) {
									exponent = 1;
							} else {
									exponent = Integer.parseInt(parts[1]);
							}
						}
						coeffsList.add(coefficient);
						exponsList.add(exponent);
				}
		}

		int numTerms = coeffsList.size();
			this.coefficients = new double[numTerms];
			this.exponents = new int[numTerms];

			for (int i = 0; i < numTerms; i++) {
					this.coefficients[i] = coeffsList.get(i);
					this.exponents[i] = exponsList.get(i);
			}
		}
	public String toString() {
		StringBuilder sb = new StringBuilder();
    boolean firstTerm = true;

		for (int i = 0; i < this.coefficients.length; i++) {
				double coeff = this.coefficients[i];
				int expon = this.exponents[i];

				if (coeff == 0) {
						continue;
				}

				if (!firstTerm && coeff > 0) {
						sb.append("+");
				}

				String coeffStr;
				if (coeff == (long) coeff) {
						coeffStr = String.format("%d", (long) coeff);
				} else {
						coeffStr = String.format("%s", coeff);
				}
				sb.append(coeffStr);

				if (expon > 0) {
						sb.append("x");
						sb.append(expon);
				}
				firstTerm = false;
			}

			if (sb.length() == 0) {
					return "0";
			}
			return sb.toString();
    }

    public void saveToFile(String fileName) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            out.print(this.toString());
        }
    	}
	public Polynomial add(Polynomial poly){
		double[] temp_coeff= new double[poly.coefficients.length+this.coefficients.length];
		int[] temp_expon= new int[poly.coefficients.length+this.coefficients.length];
		int i=0;
		int size=0;
		for(; i<this.coefficients.length; i++){
			temp_coeff[i]= this.coefficients[i];
			temp_expon[i]= this.exponents[i];
			size++;
		}
		for(int j=0; j<poly.coefficients.length; j++){
			boolean match = false;
			for(int f=0; f<this.coefficients.length;f++){
				if(this.exponents[f]==poly.exponents[j]){
					temp_coeff[f] +=poly.coefficients[j];
					match = true;
					break;		
				}
			}
		if(match==false){
			temp_coeff[i]=poly.coefficients[j];
			temp_expon[i]=poly.exponents[j];
			i++;
			size++;
				}
		}
		double[] new_coeff= new double[size];
		int[] new_expon= new int[size];
		for(int k=0; k<size; k++){
			new_coeff[k]=temp_coeff[k];
			new_expon[k]=temp_expon[k];
		}
		Polynomial result = new Polynomial(new_coeff, new_expon);
		return result;
		//if(poly.coefficients.length>this.coefficients.length)
		//{
		//	coeff= new double[poly.coefficients.length];
		//	expon= new int[poly.exponents.length];
		//	int size=coefficients.length;
		//	for(int i=0; i<size; i++)
		//	{
		//		coeff[i]=poly.coefficients[i]+this.coefficients[i];
		//		expon[i]=poly.exponents[i]+this.exponents[i];
		//	}
		//	for(int i=size; i<coeff.length; i++)
		//	{
		//		coeff[i]=poly.coefficients[i];
		//		expon[i]=poly.exponents[i];
		//	}
		//}else{
		//	coeff= new double[coefficients.length];
		//	expon= new int[exponents.length];
		//	int size=poly.coefficients.length;
		//	for(int i=0; i<size; i++)
		//	{
		//		coeff[i]=poly.coefficients[i]+this.coefficients[i];
		//		expon[i]=poly.exponents[i]+this.exponents[i];
		//	}
		//	for(int i=size; i<coeff.length; i++)
		//	{
		//		coeff[i]=coefficients[i];
		//		expon[i]=exponents[i];
		//	}
		//}
		//Polynomial result = new Polynomial(coeff, expon);
		//return result;
	}
	public double evaluate(double x){
		double result=0;
		for(int i=0; i<coefficients.length; i++){
			result= result + (coefficients[i]*(Math.pow(x,exponents[i])));
		}
		return result;
	}
	public boolean hasRoot(double x){
		if(evaluate(x)==0){
			return true;
		}
		return false;
	}
	public Polynomial multiply(Polynomial poly) {
    double[] temp_coeff = new double[this.coefficients.length * poly.coefficients.length];
    int[] temp_expon = new int[this.coefficients.length * poly.coefficients.length];
    int size = 0;

    for (int i = 0; i < this.coefficients.length; i++) {
        for (int j = 0; j < poly.coefficients.length; j++) {
            double newCoeff = this.coefficients[i] * poly.coefficients[j];
            int newExpon = this.exponents[i] + poly.exponents[j];

            boolean match = false;
            for (int k = 0; k < size; k++) {
                if (temp_expon[k] == newExpon) {
                    temp_coeff[k] += newCoeff;
                    match = true;
                    break;
                }
            }
            if (!match) {
                temp_coeff[size] = newCoeff;
                temp_expon[size] = newExpon;
                size++;
            }
        }
    }

    double[] new_coeff = new double[size];
    int[] new_expon = new int[size];
    for (int k = 0; k < size; k++) {
        new_coeff[k] = temp_coeff[k];
        new_expon[k] = temp_expon[k];
    }

    return new Polynomial(new_coeff, new_expon);
	}
}
