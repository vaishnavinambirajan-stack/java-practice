package practiceprogram;

public class smallestelementsinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numbers[]= {45,87,80,56,43};
		int smallest = numbers[0];
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]<smallest) {
				smallest=numbers[i];
			}
		}
		System.out.println("largest in an array is"+smallest);
     

	}

}
