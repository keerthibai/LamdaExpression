package LamdaExp;
import java.util.function.Function;


public class Functionfunctionalinterface {
	public static void main(String[]args) {
		Function<Integer,Integer> s=n->n*n;
		System.out.println(s.apply(5));
		System.out.println(s.apply(10));
		
				
	}

}
