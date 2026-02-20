
public class Relu implements IActivationFunction {

	@Override
	public double compute(double x) {
		
		return Math.max(0,x);
	}

}
