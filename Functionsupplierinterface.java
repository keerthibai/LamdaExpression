package LamdaExp;
import java.util.function.Supplier;
import java.util.Random;
public class Functionsupplierinterface {
	//create random otp
	public static void main(String[]args) {
		Supplier<Integer> random=() ->new Random().nextInt(100);
		System.out.println(random.get());
		}
	
}
