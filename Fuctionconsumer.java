package LamdaExp;
import java.util.function.Consumer;
public class Fuctionconsumer {
	
			public static void main(String[]args) {
				Consumer<String> s=name -> System.out.println("student: "+name);
				Consumer<Integer>m=marks ->System.out.println("marks: "+marks);
				s.accept("keerthi");
				m.accept(29);			
			}

}
