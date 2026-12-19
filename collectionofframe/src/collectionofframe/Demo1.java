package collectionofframe;
import java.util.LinkedHashMap;
public class Demo1 {
		public static void main(String[] args) {
			LinkedHashMap<Integer,String> students = new LinkedHashMap<>();
			students.put(101,"anju");
			students.put(102,"sanjana");
			students.put(103,"ananya");
			students.put(104,"ankitha");
			
			Object[] keys=students.keySet().toArray();
			for(int i=0;i<keys.length;i++) {
				System.out.println(keys[i] + " = " + students.get(keys[i]));
			}
				
			}
		}


