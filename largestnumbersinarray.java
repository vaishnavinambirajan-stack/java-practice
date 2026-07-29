package practiceprogram;

public class largestnumbersinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numbers[]= {45,87,80,56,43};
		int largest = numbers[0];
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]>largest) {
				largest=numbers[i];
			}
		}
		System.out.println("largest in an array is"+largest);
     
	}

}
