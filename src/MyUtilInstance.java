
public class MyUtilInstance {
	public double sigmoid(double x) {
		return 1/(1+Math.exp(-x));
	}
	public double relu(double x) {
		return Math.max(0, x);
	}
}


