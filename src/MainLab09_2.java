
public class MainLab09_2 {

	public static void main(String[] args) {
		double area;
		double a =3.0;
		double b =6.0;
		int n = 1000;
		//int n = Integer.MAX_VALUE;
		IFunction func = (x)->x*x;
		area = TrabezoidalRule.integrate(func,a,b,n);
		System.out.print("area is ");
		System.out.println(area);
		

	}

}
