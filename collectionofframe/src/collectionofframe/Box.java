package collectionofframe;

 class Boxdata<T> {
	private T value;
	public void setValue(T value) {
		this.value=value;
	}
	public T getValue() {
		return value;
	}

}
 public class Box{
	 public static void main(String[] args) {
		 Boxdata<Integer> b1=new Boxdata<>();
		 b1.setValue(100);
		 System.out.println(b1.getValue());
		 Boxdata<String> b2=new Boxdata<>();
		 b2.setValue("prana");
		 System.out.println(b2.getValue());
		 
	 }
 }
