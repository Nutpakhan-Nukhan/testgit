
public class MainLab09 {

	public static void main(String[] args) {
		IActivationFunction sigmoid1_1 = new Sigmoid(); //substitution principle
		double x = 0.0;
		System.out.println("sigmoid1_1 "+sigmoid1_1.compute(x));
		
		String output1 = String.format("%.2f", sigmoid1_1.compute(x));
		System.out.println("sigmoid1_1 "+output1);
		System.out.format("sigmoid1_1 = %.2f\n",sigmoid1_1.compute(x));
		
		//anonymous class
		IActivationFunction sigmoid1_2 = new IActivationFunction() {
	//inline	
			@Override
			public double compute(double x) {
				
				return 1/(1+Math.exp(-x));
			}
			
		};
		System.out.format("[by anonymous class] sigmoid1_1 = %.2f\n",sigmoid1_2.compute(x));

		
		//Lambda expression
		IActivationFunction sigmoid1_3 = (y)->1/(1+Math.exp(-y));
		System.out.format("[by Lambda expression] sigmoid1_3 = %.2f\n",sigmoid1_3.compute(x));
		
		//ReLu expression
		IActivationFunction relu1_3ReLu = (y)->Math.max(0,y);
		System.out.format("[by Lambda expression ReLu] relu1_3 = %.2f\n",relu1_3ReLu.compute(-1.5));
		
		//Static Method Reference
		//ClassName
		IActivationFunction sigmoid1_4StaticMf = MyUtil::sigmoid; //method reference
		System.out.format("[by static method ref.(sigmoid)] sigmoid1_4StaticMf = %.2f\n",sigmoid1_4StaticMf.compute(-1.5));
		IActivationFunction relu1_4StaticMf = MyUtil::relu;
		System.out.format("[by static method ref.(relu)] relu1_4StaticMf = %.2f\n",relu1_4StaticMf.compute(-1.5));
		
		//1.5
		//MyUtilInstance, none-static
		//MyUtilInstance, ins = new MyUtilInstance();
		//ins::MethodName
		MyUtilInstance instancerelu = new MyUtilInstance();
		
		IActivationFunction sigmoid1_5 = instancerelu::sigmoid;
		IActivationFunction relu1_5 = instancerelu::relu;
		System.out.format("[by non-static method ref.(sigmoid)] sigmoid1_5 = %.2f\n",sigmoid1_5.compute(-1.5));
		System.out.format("[by non-static method ref.(relu)] relu1_5 = %.2f\n",relu1_5.compute(-1.5));

		
		
	}

}
