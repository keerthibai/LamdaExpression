package LamdaExp;
@FunctionalInterface
interface Messages{
	void show();
}
public class FunctionalInterfaceL {
	public static void main(String[]args) {
			Messages m=new Messages(){
	
				public void show() {
				System.out.println("i am keerthi");
		}
				};
		m.show();
	}
}
