package LamdaExp;

import java.util.function.Predicate;

public class Advancedpredictand{
	public static void main(String[]args) {
		Predicate<Integer>p1=n->n>10;
		Predicate<Integer>p2=n->n<50;
		System.out.println((p1).and (p2).test(30));
}
}
