package LamdaExp;

public class LamE1 {
	public static void main(String[]args) {
		Runnable r=()->{
			System.out.println("hello");
			
		};
		Thread t=new Thread();
		t.start();
		r.run();
	}

}
