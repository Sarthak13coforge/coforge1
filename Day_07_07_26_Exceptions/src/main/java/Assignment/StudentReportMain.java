package Assignment;

/*
 * Studnet class{name id marks in 3 subject  mobile email branch}-- - genrerate student marks report 
	 arithmetic exception ---- average case
	Null pointer exception --- multiple student report has to be genrate
	array index out of bound
	String index out of bound
	illegal argument
	number format exception
	class casting exception

 */



public class StudentReportMain {

	public static void main(String[] args) {

		StudentReport s1 = new StudentReport(101, "Lokesh",
                new int[]{80, 90, 70},
                "9876543210",
                "lokesh@gmail.com",
                "CSE");

		
		 // only one method at a time

		/*
		 * 	
		 * 	public → kisi bhi class se access ho sakta hai.
			static → object banaye bina call kar sakte ho.
		 
		 	if public -->
		 				Main obj = new Main();
        				obj.arithmeticException(s1);
		 *
		 */
		
		
//        arithmeticException(s1);
//        nullPointerExceptionDemo();
//        arrayIndexOutOfBoundsDemo(s1);
//        stringIndexOutOfBoundsDemo(s1);
//        illegalArgumentDemo();
        //numberFormatDemo();
        classCastingDemo();
	}
	
	//==========================================================
    // 1. Arithmetic Exception (Average Div by 0)
    //==========================================================

    static void arithmeticException(StudentReport s) { // static is bez we can call it without make object

        int total = 0;

        for (int m : s.marks)
            total += m;

        int subjectCount = 0;   // div by 0;

        int average = total / subjectCount;

        System.out.println("Average = " + average);
    }
    
    //==========================================================
    // 2. Null Pointer Exception
    // Multiple student report result to null pointer when acess null student
    //==========================================================

    static void nullPointerExceptionDemo() {

        StudentReport students[] = new StudentReport[3]; // create an array for 3 student 

        students[0] = new StudentReport(101, "Amit",
                new int[]{80, 85, 90},
                "9999999999",
                "amit@gmail.com",
                "CSE");

        students[1] = null;   // Missing student

        students[2] = new StudentReport(103, "Rahul",
                new int[]{70, 75, 80},
                "8888888888",
                "rahul@gmail.com",
                "IT");

        for (StudentReport s : students) {

            //  when s is null it comes to give null excception
            s.display();
        }
    }
    
    //==========================================================
    // 3. Array Index Out Of Bound
    //==========================================================

    static void arrayIndexOutOfBoundsDemo(StudentReport s) {

        System.out.println("Subject 1 = " + s.marks[0]);
        System.out.println("Subject 2 = " + s.marks[1]);
        System.out.println("Subject 3 = " + s.marks[2]);

        // Invalid index accessing
        System.out.println("Subject 4 = " + s.marks[3]);
    }
    
    //==========================================================
    // 4. String Index Out Of Bound 
    //==========================================================

    static void stringIndexOutOfBoundsDemo(StudentReport s) {

        String email = s.email;

        System.out.println(email.charAt(50));
    }
    
    //==========================================================
    // 5. Illegal Argument Exception
    //==========================================================

    static void illegalArgumentDemo() {

        int marks = 150;

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks should be between 0 and 100.");
        }
        System.out.println("Marks Accepted");
    }
    
    
    //==========================================================
    // 6. Number Format Exception
    //==========================================================
    /*
     * Jab hum String ko number me convert karte hain aur
     * String ke andar valid number nahi hota, tab NumberFormatException aata hai. 
     */
    static void numberFormatDemo() {

        String studentId = "10A5";

        int id = Integer.parseInt(studentId);

        System.out.println(id);
    }
    
    //==========================================================
    // 7. Class Casting Exception
    //==========================================================
	/*
	 * Jab hum ek object ko galat class me convert (cast) karte hain.
	 * Yahan "Lokesh" ek String object hai.
	 * StudentReport s = (StudentReport) obj;
		Yahan Java se kaha ja raha hai:
		Jo object obj ke andar hai, use StudentReport object maan lo.
		Lekin obj ke andar to String object hai, StudentReport object nahi.
	 */
    
  
    static void classCastingDemo() {

        Object obj = "Lokesh";

        StudentReport s = (StudentReport) obj;

        System.out.println(s.name);
    }


}
