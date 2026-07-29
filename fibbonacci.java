package practiceprogram;

public class fibbonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=7;
		int	first=0, second=1;
		for(int i=1;i<=n;i++) {
		    int next=first+second;
			first=second;
			second=next;
			System.out.println("the fibbonnaci series"+n+"is"+first);
		}
		
		
         
	}

}
