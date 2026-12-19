package svpp;

public class demo1 {
	
		static class A{
			void run() {
				System.out.println("running");
			}
		}
		static class B extends A{
			void stop() {
				System.out.println("stopped");
				
		}
		}
		
			public static void main(String[] args) {
				B b=new B();
				b.run();
				b.stop();
		}
	}


