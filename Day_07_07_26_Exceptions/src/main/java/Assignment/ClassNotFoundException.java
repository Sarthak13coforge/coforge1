package Assignment;

/*
 * Ye exception tab aata hai jab program runtime par kisi class ko uske 
 * naam se load karne ki koshish karta hai, lekin wo class exist nahi karti.
 * 
 */
public class ClassNotFoundException {
	public static void main(String[] args) throws java.lang.ClassNotFoundException  {
//		Class.forName("Assignment.StudentReport"); // class ko search uske package k name se 
		Class.forName("Assignment.StudentReport1");
		System.out.println("Program End");
	}
}
