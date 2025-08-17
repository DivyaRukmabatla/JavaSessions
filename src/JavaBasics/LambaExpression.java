package JavaBasics;

public class LambaExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SumCalculator sumCalculator = (x, y) -> x + y;
        int result = sumCalculator.sum(7, 6);
        System.out.println("Sum 7,6): " + result);
        result = sumCalculator.sum(15, -35);
        System.out.println("Sum 15, -35): " + result);

	}

}
