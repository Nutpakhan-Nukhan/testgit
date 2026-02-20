
public class MyUtil {
	public static double sigmoid(double x) {
		return 1/(1+Math.exp(-x));
	}
	public static double relu(double x) {
		return Math.max(0,x);
	}
}
