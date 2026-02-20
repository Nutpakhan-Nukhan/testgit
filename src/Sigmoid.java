import java.lang.runtime.ObjectMethods;

public class Sigmoid implements IActivationFunction {

	@Override
	public double compute(double x) {
		
		return 1/(1+Math.exp(-x));
	}

}
