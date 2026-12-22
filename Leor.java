package LamdaExp;

import java.util.function.Predicate;

public class Leor {
		public static void main(String[]args) {
			Predicate<Integer>p1=n->n>10;
			Predicate<Integer>p2=n->n<50;
			System.out.println((p1).and (p2).test(30));
			System.out.println(p1.or(p2).test(5));
			System.out.println(p1.negate().test(-25));
	}
	}


