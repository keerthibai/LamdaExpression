package LamdaExp;
@FunctionalInterface
interface Mess{
	void show();
}
public class Le {
	public static void main(String[]args) {
				Mess m=()->{
		
					
					System.out.println("i am keerthi");
			
					};
			m.show();
		}
}
