package collectionofframe;
 
 class Box1data<T,U> {
		private T value;
		private U name;
		public void setValue(T value, U name) {
			this.value=value;
			this.name=name;
		}
		public T getValue() {
			return value;
		}
		public U getname() {
			return name;
			
		}

	}
	 public class Box1{
		 public static void main(String[] args) {
			 Box1data<Integer, String> b1=new Box1data<>();
			 b1.setValue(1000,"prana");
			 System.out.println(b1.getValue());
			 Box1data<String, Integer> b2=new Box1data<>();
			 b2.setValue("prana",2000);
			 System.out.println(b2.getValue());
			 
		 }
	 }



