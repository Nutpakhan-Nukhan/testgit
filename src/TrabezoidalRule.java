
public class TrabezoidalRule {
	public static double integrate(IFunction func,double a,double b,int n) {
		double deltaX = (b-a)/n;
		double totalArea = 0;
		double x_i = 0;
		//looping
		double x_0 = a;
		double x_n = a+n*deltaX;
		double f_0 = func.f(x_0);
		double f_n = func.f(x_n);
		
		totalArea = f_0+f_n;
		for(int i=0;i<n;i++) {
			//x_i
			x_i = a+i*deltaX;
			totalArea += 2*func.f(x_i);
			
		}
		
		
		return totalArea*deltaX/2;
	}

}
