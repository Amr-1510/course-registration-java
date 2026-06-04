import java.util.Stack;
import java.util.Scanner;
public class dsProject {
    public static void main(String[] args) throws Exception {
        

        Scanner scan = new Scanner(System.in);
        boolean run = true;
        Student student = new Student(); 
        Course course = new Course();
        Enrollment enrollment = new Enrollment(student, course);

        while (run) {
            System.out.println("---------------------------------------------------------------");
            System.out.println("\n University Course Registration System:");
            System.out.println("---------------------------------------------------------------");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Remove Student");
            System.out.println("4. Remove Course");
            System.out.println("5. Get Last Student Added");
            System.out.println("6. Get Last Course Added");
            System.out.println("7. Enroll Student");
            System.out.println("8. Remove Enrollment");
            System.out.println("9. Displays all courses a student is enrolled in.");
            System.out.println("10. Displays all students enrolled in a course.");
            System.out.println("11. Sort Students of a Course By ID");
            System.out.println("12. Sort Courses of a Student By ID");
            System.out.println("13. Checks if a course is complete or not");
            System.out.println("14. Checks if a student is normal or not");
            System.out.println("15. Display all students ");
            System.out.println("16. Display all courses ");
            System.out.println("17. Clear all students");
            System.out.println("18. Clear all courses");
            System.out.println("19. Clear all enrollments");
            System.out.println("20. Undo enrollment ");
            System.out.println("21. Redo enrollment");
            System.out.println("22. Exit");
            System.out.println("---------------------------------------------------------------");
            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();
            scan.nextLine(); 


            switch (choice) {
                case 1:

                System.out.print("Enter student ID : ");
                int addID = scan.nextInt();
                scan.nextLine();
                System.out.print("Enter student name : ");
                String addName = scan.nextLine();
                student.addStudent(addID,addName);
                    break;

                case 2 : 

                System.out.print("Enter course ID : ");
                int addcID = scan.nextInt();
                scan.nextLine();
                System.out.print("Enter course name : ");
                String addcName = scan.nextLine();
                course.addCourse(addcID, addcName);
                break;

                case 3 : 

                System.out.print("Enter student ID : ");
                int removeID = scan.nextInt();
                scan.nextLine();
                student.removeStudent(removeID);
                    break;

            
                case 4 : 

                System.out.print("Enter Course ID : ");
                int removecID = scan.nextInt();
                scan.nextLine();
                course.removeCourse(removecID);
                    break;

                case 5 :
                student.getLastStudent();
                break;

                case 6 : 
                course.getLastCourse();
                break;

                case 7 :

                System.out.print("Enter student ID : ");
                int enrollID = scan.nextInt();
                scan.nextLine();
                System.out.print("Enter course ID : ");
                int enrollcID = scan.nextInt();
                scan.nextLine();
                enrollment.enrollStudent(enrollID, enrollcID);
                break;

                case 8 : 

                System.out.print("Enter student ID : ");
                int RenrollID = scan.nextInt();
                scan.nextLine();
                System.out.print("Enter course ID : ");
                int RenrollcID = scan.nextInt();
                scan.nextLine();
                enrollment.removeEnrollment(RenrollID, RenrollcID);
                break;

                case 9 : 

                System.out.print("Enter student ID : ");
                int listID = scan.nextInt();
                scan.nextLine();
                enrollment.listCoursesByStudent(listID);
                break;

                case 10 : 
                System.out.print("Enter course ID : ");
                int listCID = scan.nextInt();
                scan.nextLine();
                enrollment.listStudentsByCourse(listCID);
                break;

                case 11 :
                
                System.out.print("Enter course ID : ");
                int sortCID = scan.nextInt();
                scan.nextLine();
                enrollment.sortStudentsByID(sortCID);
                break;

                case 12 :

                System.out.print("Enter student ID : ");
                int sortID = scan.nextInt();
                scan.nextLine();
                enrollment.SortCourseByID(sortID);
                break;

                case 13 :

                System.out.print("Enter course ID : ");
                int fullID = scan.nextInt();
                scan.nextLine();
                if(enrollment.isfullCourse(fullID)){
                    System.out.println("This course is full");
                }else{
                    System.out.println("This course isn't full");
                }
                break;

                case 14 :
                System.out.print("Enter student ID : ");
                int normID = scan.nextInt();
                scan.nextLine();
                enrollment.isnormalstudent(normID);
                break;

                case 15 : 
                student.listStudents();
                break;

                case 16 :
                course.listCourses();
                 break;

                case 17 : 
                student.clearAllStudents();
                break;
                
                case 18 :
                course.clearAllCourses();
                break;

                case 19 :
                enrollment.clearAllEnrollments();
                break;

                case 20 :
                enrollment.undoEnrollment();
                break;
                case 21 :
                enrollment.redoEnrollment();
                break;
                case 22 :
                System.out.println("Exiting...");
                System.out.println("---------------------------------------------------------------");
                run=false;
                 break;

            
                default:
                System.out.println("---------------------------------------------------------------");
                System.out.println();
                    System.out.println("Invalid choice! Please try again.");
                    System.out.println();
                    System.out.println("---------------------------------------------------------------");

                    break;
            }



 
        }

        

        
    }
}

class studentNode{

    private int studentID;
    private String studentName;
    public studentNode next ;
    public studentNode prev ;

   public studentNode(int studentID , String studentName){ //constructor for student node initial values
    
    this.studentID=studentID;
    this.studentName=studentName;
    
    } 

    public void setStudentID(int studentID){
        this.studentID = studentID;
    }

    public int getStudentID(){
        return studentID;
    }

    public void setStudentName(String studentName){
        this.studentName = studentName ;
    }

    public String getStudentName(){
        return studentName;
    }

}


class Student{

studentNode head ;
studentNode tail ;
Enrollment enrollment; // reference to Enrollment

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }

    public boolean isStudentFound (int studentID) { // check if the student in the students list 

        studentNode current = head;
        while (current != null) {

            if (current.getStudentID() == studentID) {

                return true ;
            }
            current = current .next;
            
        }
        return false ;

    }

    public void addStudent(int studentID , String studentName){  //add new student in the student list
    if(isStudentFound(studentID)){  //check if the student in the student list  
        System.out.println("Student with ID : " + studentID + " is already exists");
        return ;
    }
studentNode newNode = new studentNode(studentID , studentName);
    if(head == null && tail == null){ //student list is empty 
        head = tail = newNode; //first student
    }else{
        tail.next = newNode ;
        newNode.prev = tail ;
        tail = newNode ;
    }
    System.out.println("Student added :" + studentName );
}


public studentNode getLastStudent(){ //get last student added in the student list
    if(tail != null){
        System.out.println("Last student added : ID =" + tail.getStudentID() +", Name = " + tail.getStudentName());
    }
    else{
        System.out.println("No student in the list");
    }
    return tail ;
 
}
        

    


    public void removeStudent(int studentID) {
        if (!isStudentFound(studentID)) {
            System.out.println("Student "+ studentID+" not found");
            return;
        }
         //remove all enrollments for this student
         if (this.enrollment != null) {
            enrollment.removeEnrollmentsForStudent(studentID);
        }
        studentNode current = head;
        //Find student to remove
        while (current != null && current.getStudentID() != studentID) {
            current = current.next;
        }

        //Remove node
        if (current.prev != null) {
            current.prev.next = current.next;
        } else {
            head = current.next; //Removing head
        }
        if (current.next != null) {
            current.next.prev = current.prev;
        } else {
            tail = current.prev; //Removing tail
        }
        System.out.println("Student "+ studentID+" removed successfully");
    }

    public void listStudents() {
        studentNode p1 = head;
        System.out.println("--------------------------------------");
        System.out.println("Available Students:");
        System.out.println("--------------------------------------");
    
        if (p1 == null) {
            System.out.println("<<<<<<<<<< No students found. >>>>>>>>>>");  
            return;
        } else {
            while (p1 != null) {
                System.out.println(p1.getStudentName() + " : " + p1.getStudentID());
                p1 = p1.next;
            }
        }
    
        System.out.println("--------------------------------------");
    }
    

    public void clearAllStudents() { // reset
        head = null;
        tail = null;
        System.out.println("All students removed.");
    }


}



class courseNode{


    private int courseID;
    private String courseName;
    public courseNode next ;
    public courseNode prev ;

   public courseNode(int courseID , String courseName){ //constructor for course node initial values
    
    this.courseID=courseID;
    this.courseName=courseName;


}

    public void setCourseID(int courseID){
        this.courseID = courseID ;
    }

    public int getCourseID(){
        return courseID;

    }

    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    public String getCourseName(){
        return courseName;
    }


}


class Course{

courseNode head;
courseNode tail;
Enrollment enrollment; // reference to Enrollment

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }

public boolean isCourseFound (int courseID) { // check if the course is in the courses list 

    courseNode current = head;
    while (current != null) {

        if (current.getCourseID() == courseID) {

            return true ;
        }
        current = current .next;
        
    }
    return false ;

}


public void addCourse(int courseID ,String courseName){ //add new course in the course list
    if(isCourseFound(courseID)) { //check if the course in the course list 
    System.out.println("Course with ID : " + courseID + " is already exists");
        return ;
}
courseNode newNode = new courseNode(courseID , courseName);
    if(head == null && tail == null){ //course list is empty
        head = tail = newNode; //first course
    }else{
        tail.next = newNode ;
        newNode.prev = tail ;
        tail = newNode ;
    }
    System.out.println("Course added :" + courseName);
}


public courseNode getLastCourse(){ //get last course added in the course list 
    if(tail != null){
      System.out.println("Last course added : ID = " + tail.getCourseID() + ", Name = " + tail.getCourseName());
  }
  else{
      System.out.println("No course in the list");
  }
  return tail ;
}






 public void removeCourse(int courseID) {
    if (!isCourseFound(courseID)) {
        System.out.println("Course "+ courseID+" not found");
        return;
    }
    //remove all enrollments for this course
    if (this.enrollment != null) {
        enrollment.removeEnrollmentsForCourse(courseID);
    }
    courseNode current = head;
    // Find the course to remove
    while (current != null && current.getCourseID() != courseID) {
        current = current.next;
    }
    // Remove the node
    if (current.prev != null) {
        current.prev.next = current.next;
    } else {
        head = current.next; // Removing head
    }
    if (current.next != null) {
        current.next.prev = current.prev;
    } else {
        tail = current.prev; // Removing tail
    }
    System.out.println("Course "+ courseID + " removed successfully");
}


public void clearAllCourses() { // reset 
    head = null;
    tail = null;
    System.out.println("All courses removed.");
}


public void listCourses() {
    courseNode p2 = head;
    System.out.println("--------------------------------------");
    System.out.println("Available Courses:");
    System.out.println("--------------------------------------");

    if (p2 == null) {
        System.out.println("<<<<<<<<<<No Courses found.>>>>>>>>>>");
        System.out.println("--------------------------------------");
        return;
    }

    while (p2 != null) {
        System.out.println(p2.getCourseName() + " : " + p2.getCourseID());
        p2 = p2.next;
    }

    System.out.println("--------------------------------------");
}



}

class enrollmentNode {


    private int studentID;  
    private int courseID;   
    public enrollmentNode next;  
    public enrollmentNode prev;  

    public enrollmentNode(int studentID, int courseID) {  //constructor for enrollment node initial values
        this.studentID = studentID;
        this.courseID = courseID;
        
    }

    public void setStudentID(int studentID){
        this.studentID=studentID;
    }
    public int getStudentID(){
        return studentID;
    }


    public void setCourseID(int courseID){
        this.courseID=courseID;
    }
    public int getCourseID(){
        return courseID;
    }
}

class EnrollmentAction {
    String actionType; // "enroll" or "remove"
    int studentID;
    int courseID;

    public EnrollmentAction(String actionType, int studentID, int courseID) { // constructor of the class
        this.actionType = actionType;
        this.studentID = studentID;
        this.courseID = courseID;
    }
}

class Enrollment {
Stack<EnrollmentAction> undoStack = new Stack<>(); 
Stack<EnrollmentAction> redoStack = new Stack<>();
 private enrollmentNode head;
 private enrollmentNode tail;
 private Student student; // to use isStudentFound
 private Course course  ; // to use isCourseFound

 public Enrollment(Student student, Course course) { //constructor
    this.student = student;
    this.course = course;
}


   public void enrollStudent(int studentID , int courseID){ // enrollment 

    enrollmentNode newEnrollmentNode = new enrollmentNode(studentID, courseID);

    boolean studentFound = student.isStudentFound(studentID);
    boolean courseFound =  course.isCourseFound(courseID);
    boolean fullCourse = isfullCourse(courseID);
    
    if (countCoursesForStudent(studentID)>=7) { //check if student can't enroll courses any more 
        System.out.println("This student has reached the maximum number of courses ,Enrollment failed");
        return;
    }

    if (fullCourse) { // check if the course is full 
    System.out.println("This course if full , Enrollment failed ");
    return;
    }

    if (!studentFound && !courseFound) {
        System.out.println("This Student and this course aren't found in the lists ");
        return;
        
    }else if (!courseFound) {
        System.out.println("Course isn't found in the Courses list");
        return;

    }else if (!studentFound) {
        System.out.println("Student isn't found in the Students list");
        return;
 
    }else{ // the student and the course exist in the their lists 
        
    if (!isEnrolled(newEnrollmentNode.getStudentID(), newEnrollmentNode.getCourseID())) { // check if this enrollment was done before 

        if (head == null) {

            head = tail = newEnrollmentNode;
            
        } else {
    
           tail.next = newEnrollmentNode;
           newEnrollmentNode.prev = tail;
           tail = newEnrollmentNode ;
    
        }

        System.out.println("Enrollment was done successfully.");

        undoStack.push(new EnrollmentAction("enroll", studentID, courseID));//push the enroll action to undostack
    redoStack.clear(); // clear the redostack 
        
    }else{

        System.out.println("This student enrolled this course before");
    }
        
    }


   }

   public void removeEnrollment(int studentID, int courseID) {
    
    if (!isEnrolled(studentID, courseID)) { // Check if enrollment exists
        System.out.println("Enrollment does not exist to be removed.");
        return;
    }

    // if (countStudentsInCourse(courseID) <= 20) {
    //     System.out.println("Cannot remove student - course would have fewer than 20 students");
    //     return;
    // }

    // if (countCoursesForStudent(studentID) <= 2) {
    //     System.out.println("Cannot remove course - student would be registered for fewer than 2 courses");
    //     return;
    // }

    
    enrollmentNode current = head; // Find the enrollment to remove
    while (current != null) {
        if (current.getStudentID() == studentID && current.getCourseID() == courseID) {
            // Push to undo stack before removing
            undoStack.push(new EnrollmentAction("remove", studentID, courseID));
            redoStack.clear(); // Clear redo stack when new action is performed
            
            // Remove the node from the enrollment list
            if (current == head && current == tail) { 
                head = tail = null; // Only node in the list
            } else if (current == head) {
                head = current.next;
                head.prev = null; // Remove head node
            } else if (current == tail) {
                tail = current.prev;
                tail.next = null; // Remove tail node
            } else {
                current.prev.next = current.next;
                current.next.prev = current.prev; // Remove middle node
            }
            
            System.out.println("Removed enrollment: Student " + studentID + " from Course " + courseID);
            return;
        }
        current = current.next;
    }
}
    

public void removeEnrollmentsForStudent(int studentID) { // Removes all enrollments for student
    enrollmentNode current = head;
    while (current != null) {
        enrollmentNode nextNode = current.next; // Store next node before removing
        if (current.getStudentID() == studentID) {
            removeEnrollment(studentID, current.getCourseID());
        }
        current = nextNode; // Move to the next node
    }
}
public void removeEnrollmentsForCourse(int courseID) { // Removes all enrollments for course
    enrollmentNode current = head;
    while (current != null) {
        enrollmentNode nextNode = current.next; // Store next node before removing
        if (current.getCourseID() == courseID) {
            removeEnrollment(current.getStudentID(), courseID);
        }
        current = nextNode; // Move to the next node
    }
}
public void sortStudentsByID(int courseID) {
    if (head == null || head.next == null) {
        return; 
    }

    boolean swapped;
    do {
        swapped = false;
        enrollmentNode current = head;

        while (current != null) {
            
            if (current.getCourseID() != courseID) {
                current = current.next;
                continue;
            }

            enrollmentNode nextNode = current.next;

            
            while (nextNode != null && nextNode.getCourseID() != courseID) {
                nextNode = nextNode.next;
            }

            if (nextNode != null && current.getStudentID() > nextNode.getStudentID()) {
                
                enrollmentNode prev = current.prev;
                enrollmentNode nextNext = nextNode.next;

                
                if (prev != null) {
                    prev.next = nextNode;
                }
                nextNode.prev = prev;

                
                nextNode.next = current;
                current.prev = nextNode;

                current.next = nextNext;
                if (nextNext != null) 
                    nextNext.prev = current;

                
                if (current == head) 
                    head = nextNode;

                
                swapped = true;
            } else {
                current = nextNode; 
            }
        }
    } while (swapped);
}


public void SortCourseByID(int studentID) {
    if (head == null || head.next == null) {
        return; 
    }

    boolean swapped;
    do {
        swapped = false;
        enrollmentNode current = head;

        while (current != null) {
            
            if (current.getStudentID() != studentID) {
                current = current.next;
                continue;
            }

            enrollmentNode nextNode = current.next;

            
            while (nextNode != null && nextNode.getStudentID() != studentID) {
                nextNode = nextNode.next;
            }

            if (nextNode != null && current.getCourseID() > nextNode.getCourseID()) {
                
                enrollmentNode prev = current.prev;
                enrollmentNode nextNext = nextNode.next;

                
                if (prev != null) {
                    prev.next = nextNode;
                }
                nextNode.prev = prev;

                
                nextNode.next = current;
                current.prev = nextNode;

                current.next = nextNext;
                if (nextNext != null) nextNext.prev = current;

                
                if (current == head) head = nextNode;

                
                swapped = true;
            } else {
                current = nextNode; // Continue forward
            }
        }
    } while (swapped);
}

public void listCoursesByStudent(int studentID) {
    enrollmentNode tmp1 = head;
    boolean found = false;

    System.out.println("--------------------------------------");
    System.out.println("Courses for Student ID: " + studentID);
    System.out.println("--------------------------------------");

    while (tmp1 != null) {
        if (tmp1.getStudentID() == studentID) {
            status = true;
            courseNode tmp11 = course.head;
            while (tmp11 != null) {
                if (tmp11.getCourseID() == tmp1.getCourseID()) {
                    System.out.println("Course: " + tmp11.getCourseName() + " (" + tmp1.getCourseID() + ")");
                }
                tmp11 = tmp11.next;
            }
        }
        tmp1 = tmp1.next;
    }

    if (!status) {
        System.out.println("Student " + studentID + " not found.");
    }

    System.out.println("--------------------------------------");
}


public void listStudentsByCourse(int courseID) {
    enrollmentNode tmp2 = head;
    boolean status2 = false;

    System.out.println("--------------------------------------");
    System.out.println("Students for Course ID: " + courseID);
    System.out.println("--------------------------------------");

    while (tmp2 != null) {
        if (tmp2.getCourseID() == courseID) {
            matchFound = true;
            studentNode tmp22 = student.head;
            while (tmp22 != null) {
                if (tmp22.getStudentID() == tmp2.getStudentID()) {
                    System.out.println("Student: " + tmp22.getStudentName() + " (" + tmp2.getStudentID() + ")");
                }
                tmp22 = tmp22.next;
            }
        }
        tmp2 = tmp2.next;
    }

    if (!status2) {
        System.out.println("Course " + courseID + " not found.");
    }

    System.out.println("--------------------------------------");
}







   public boolean isEnrolled(int studentID , int courseID){ // check if this enrollment was done before

      enrollmentNode current = head;
      while (current != null ) {

        if (current.getStudentID() == studentID && current.getCourseID() == courseID ) {

            return true ; // enrolled
        }

        current = current.next;
        
        
      }

      return false ; //not enrolled

   }



   public void clearAllEnrollments() { // reset
    head = null;
    tail = null;
    System.out.println("All enrollments removed.");
}



public boolean isfullCourse(int courseID) { // check if the course if full
    int count = 0;
    enrollmentNode current = head;
    while (current != null) {
        if (current.getCourseID() == courseID) {
            count++;
        }
        current = current.next;
    }
   
    return count >= 30;
}


public boolean isnormalstudent(int studentID) { // check the coursrs of student (2-7)
    int count = 0;
    enrollmentNode current = head;
    while (current != null) {
        if (current.getStudentID() == studentID) {
            count++;
        }
        current = current.next;
    }
    if (count >= 2 && count <= 7) {
        System.out.println("This student is normal ");
        
    }else{
        System.out.println("This student isn't normal ");
    }
    return count >= 2 && count <= 7;
}


public int countStudentsInCourse(int courseID) {
    int count = 0;
    enrollmentNode current = head;
    while (current != null) {
        if (current.getCourseID() == courseID) {
            count++;
        }
        current = current.next;
    }
    return count;
}

public int countCoursesForStudent(int studentID) {
    int count = 0;
    enrollmentNode current = head;
    while (current != null) {
        if (current.getStudentID() == studentID) {
            count++;
        }
        current = current.next;
    }
   return count;
}

public void undoEnrollment() {
    if (undoStack.isEmpty()) {
        System.out.println("Nothing to undo.");
        return;
    }

    EnrollmentAction action = undoStack.pop();
    if (action.actionType.equals("enroll")) {
        removeEnrollment(action.studentID, action.courseID); // the opposite of the action 
        redoStack.push(new EnrollmentAction("enroll", action.studentID, action.courseID)); //push the enroll action to redostack
    } else if (action.actionType.equals("remove")) {
        enrollStudent(action.studentID, action.courseID); // the opposite of the action 
        redoStack.push(new EnrollmentAction("remove", action.studentID, action.courseID)); //push the remove action to redostack
    }
}




public void redoEnrollment() {
    if (redoStack.isEmpty()) {
        System.out.println("Nothing to redo.");
        return;
    }

    EnrollmentAction action = redoStack.pop();
    if (action.actionType.equals("enroll")) {
        enrollStudent(action.studentID, action.courseID);
        undoStack.push(new EnrollmentAction("enroll", action.studentID, action.courseID));
    } else if (action.actionType.equals("remove")) {
        removeEnrollment(action.studentID, action.courseID);
        undoStack.push(new EnrollmentAction("remove", action.studentID, action.courseID));
    }
}

   


}