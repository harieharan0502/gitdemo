package arrays;
import java.util.ArrayList;
public class FindInt {
	

	public class Main {
	    public static void main(String[] args) {

	        ArrayList<Object> list = new ArrayList<>();

	        list.add("Java");
	        list.add(10);
	        list.add("Python");
	        list.add(20);
	        list.add(30.5);
	        list.add(40);
	        list.add(true);

	        for (Object obj : list) {
	        	try {
	                Integer num = (Integer) obj;
	                System.out.println(num);
	            } catch (Exception e) {
	                // ignore non-integer values
	            }
	            }
	        }
	    }
	}

