package LamdaExp;
import java.util.function.Predicate;
public class StpasfaiPredicate {
		public static void main(String[]args) {
			Predicate<Integer>result=marks->marks >=40;
			System.out.println("student1" +result.test(30));
			System.out.println("student2" +result.test(50));
}
}
