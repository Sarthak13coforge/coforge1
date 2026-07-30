package Assignment;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor


public class StudentReport {
	public int id;
	public String name;
	public int[] marks;   // 3 subjects
	public String mobile;
	public String email;
	public String branch;
    
    void display() {
    	System.out.println("*********************************");
        System.out.println("ID      : " + id);
        System.out.println("Name    : " + name);
        System.out.println("Branch  : " + branch);
        System.out.println("Mobile  : " + mobile);
        System.out.println("Email   : " + email);

        System.out.println("Marks :");

        for(int i = 0; i < marks.length; i++) {
            System.out.println("Subject No " + (i + 1) + " : " + marks[i]);
        }
        System.out.println(" ");
    }
}
