import java.util.Set;
import java.util.TreeSet;

public class Test {
	public static void main(String[] args) {
		Customer c1 = new Customer(11, "Om");
		Customer c2 = new Customer(02, "Pratik");
		Customer c3 = new Customer(5, "Akash");
		Set set = new TreeSet();
		set.add(c1);
		set.add(c2);
		set.add(c3);
		System.out.println(set);
		
		
	}

}
class Customer implements Comparable<Customer>{
	private int id;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}
	public Customer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
//	@Override
//	public int compareTo(Customer o) {
//		
//		return this.id -o.getId();
//	}
	@Override
	public int compareTo(Customer o) {
		// TODO Auto-generated method stub
		return this.name.compareTo(o.getName()); 
	}
	
}
