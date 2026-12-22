package LamdaExp;
interface Calculators{
	int multiply(int a,int b) ;
}
public class Lewithoutcurlybrace {
	
		public static void main(String[]args) {
			Calculators c=(a,b)->a*b;
			System.out.println(c.multiply(100,1));
			}

			
}
