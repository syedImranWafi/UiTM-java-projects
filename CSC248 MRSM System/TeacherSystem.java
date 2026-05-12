import java.util.*;
import java.io.*;
import javax.swing.JOptionPane;

public class TeacherSystem {

    static Stack<Teacher> teacherStack = new Stack<>();
    static Stack<Teacher> tempStack = new Stack<>();

    public static void main(String[] args) {

        if (!login()) {
            System.out.println("Login cancelled. System exiting.");
            return;
        }

        loadData();   // load after successful login

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==========================");
            System.out.println("     TEACHER SYSTEM");
            System.out.println("==========================");
            System.out.println("1. Search Teacher");
            System.out.println("2. Edit Teacher");
            System.out.println("3. Remove Teacher");
            System.out.println("4. Display Teachers by School");
            System.out.println("5. Insert Teacher");
            System.out.println("0. Exit & Save");
            System.out.print("Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Teacher t = searchByID(teacherStack, tempStack);
                    if (t != null) System.out.println(t);
                    break;
                    
                case 2:
                    Teacher editTeacher = searchByID(teacherStack, tempStack);
                    if (editTeacher != null) {
                        editData(editTeacher, teacherStack);
                    }
                    break;

                case 3: 
                    removeTeacher();
                    break;
                    
                case 4:
                    traverseBySchool();
                    break;
                    
                case 5:
                    insertTeacher();
                    break;

                case 0:
                    saveData();
                    System.out.println("Data saved. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
             }

        } while (choice != 0);
    }

    public static void loadData() {
        try {
            Scanner in = new Scanner(new File("TeacherData.txt"));

            while (in.hasNextLine()) {
                StringTokenizer st = new StringTokenizer(in.nextLine(), ";");
                teacherStack.push(new Teacher(
                        st.nextToken(),
                        st.nextToken(),
                        st.nextToken(),
                        st.nextToken(),
                        st.nextToken(),
                        st.nextToken()
                ));
            }
        } catch (Exception e) {
            System.out.println("File not found.");
        }
    }

    public static Teacher searchByID(Stack<Teacher> t, Stack<Teacher> b) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Teacher ID (0 to cancel): ");
        String id = sc.nextLine();

        if (id.equals("0")) return null;

        Teacher found = null;

        while (!t.isEmpty()) {
            Teacher temp = t.pop();
            if (temp.getTeacherID().equalsIgnoreCase(id)) {
                found = temp;
            }
            b.push(temp);
        }

        restoreStack(b, t);

        if (found == null)
            JOptionPane.showMessageDialog(null, "Teacher not found");
        else
            JOptionPane.showMessageDialog(null, "Teacher found");

        return found;
    }
    
    public static void insertTeacher() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Teacher ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Branch: ");
        String branch = sc.nextLine();
        System.out.print("Position: ");
        String position = sc.nextLine();
        System.out.print("Subject: ");
        String subject = sc.nextLine();

        teacherStack.push(new Teacher(id, name, phone, branch, position, subject));
        
        JOptionPane.showMessageDialog(null, "New teacher inserted");
    }

    public static void editData(Teacher input, Stack<Teacher> t){
        Scanner inKeyboard = new Scanner(System.in);
        int choice = 0;
        System.out.println("\n==========================");
        System.out.println("\n  SELECT DATA TO CHANGE");
        System.out.println("\n==========================");
        System.out.println("\n1. Name");
        System.out.println("\n2. Telephone number");
        System.out.println("\n3. Work Branch");
        System.out.println("\n0. Exit");
        System.out.println("\n==========================");
        choice = inKeyboard.nextInt();
        inKeyboard.nextLine();
        do{
            if(choice == 1){
                String newName = "";
                do{
                    if(newName.equalsIgnoreCase(input.getName())){
                        JOptionPane.showMessageDialog(null, "ERROR: You entered the same data. Make sure to enter a different data.");
                    }
                    System.out.println("\nEnter New Name(Enter 0 to cancel): ");
                    newName = inKeyboard.nextLine();
                }while(newName.equalsIgnoreCase(input.getName()) && (!newName.equals("0")));
                if (!newName.equals("0")){
                    input.setName(newName);
                }
            }else if(choice == 2){
                String newTelephoneNumber = "";
                do{
                    if(newTelephoneNumber.equalsIgnoreCase(input.getPhoneNumber())){
                        JOptionPane.showMessageDialog(null, "ERROR: You entered the same data. Make sure to enter a different data.");
                    }
                    System.out.println("\nEnter New Phone Number(Enter 0 to cancel): ");
                    newTelephoneNumber = inKeyboard.nextLine();
                }while(newTelephoneNumber.equalsIgnoreCase(input.getPhoneNumber()) && (!newTelephoneNumber.equals("0")));
                if (!newTelephoneNumber.equals("0")){
                    input.setPhoneNumber(newTelephoneNumber);
                }
            }else if(choice == 3){
                String newWorkBranch = "";
                int choiceSchool = 0;
                do{
                    if(newWorkBranch.equalsIgnoreCase(input.getWorkBranch())){
                        JOptionPane.showMessageDialog(null, "ERROR: You entered the same data. Make sure to enter a different data.");
                    }
                    System.out.println("\nEnter Number Of The New Work Branch:\n1. MRSM Kepala Batas\n2.MRSM Transkrian\n3.MRSM Balik Pulau\n0.Exit ");
                    choiceSchool = inKeyboard.nextInt();
                    if(choiceSchool == 1){
                        newWorkBranch = "MRSM Kepala Batas";
                    }else if (choiceSchool == 2){
                        newWorkBranch = "MRSM Transkrian";
                    }else if (choiceSchool == 3){
                        newWorkBranch = "MRSM Balik Pulau";
                    }
                }while(newWorkBranch.equalsIgnoreCase(input.getWorkBranch()) && (choiceSchool != 0));
                if (choiceSchool != 0){
                    input.setWorkBranch(newWorkBranch);
                }
            }
            
            System.out.println("\nUPDATED INFORMATION:");
            System.out.println(input.toString());
            System.out.println("\n==========================");
            System.out.println("\n  SELECT DATA TO CHANGE");
            System.out.println("\n==========================");
            System.out.println("\n1. Name");
            System.out.println("\n2. Telephone number");
            System.out.println("\n3. Work Branch");
            System.out.println("\n0. Exit");
            System.out.println("\n==========================");
            choice = inKeyboard.nextInt();
            inKeyboard.nextLine();
        }while(choice != 0);
        
        t.push(input);
    }

    public static void removeTeacher() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Teacher ID to remove: ");
        String id = sc.nextLine();

        boolean removed = false;

        while (!teacherStack.isEmpty()) {
            Teacher t = teacherStack.pop();
            if (!t.getTeacherID().equalsIgnoreCase(id)) {
                tempStack.push(t);
            } else {
                removed = true;
            }
        }

        restoreStack(tempStack, teacherStack);

        if (removed)
            JOptionPane.showMessageDialog(null, "Teacher removed");
        else
            JOptionPane.showMessageDialog(null, "Teacher not found");
    }

    public static void traverseBySchool() {
        Scanner sc = new Scanner(System.in);
        int choiceSchool = 0;
        String selectedSchool = "";

        System.out.println("\n==========================");
        System.out.println(" VIEW TEACHER BY SCHOOL");
        System.out.println("==========================");
        System.out.println("1. MRSM Kepala Batas");
        System.out.println("2. MRSM Transkrian");
        System.out.println("3. MRSM Balik Pulau");
        System.out.println("0. Exit");
        System.out.print("Choice: ");

        choiceSchool = sc.nextInt();
        sc.nextLine();

        if (choiceSchool == 0) return;

        if (choiceSchool == 1)
            selectedSchool = "MRSM Kepala Batas";
        else if (choiceSchool == 2)
            selectedSchool = "MRSM Transkrian";
        else if (choiceSchool == 3)
            selectedSchool = "MRSM Balik Pulau";
        else {
            System.out.println("Invalid choice");
            return;
        }

        boolean found = false;

        System.out.println("\n===== TEACHERS FROM " + selectedSchool + " =====");

        while (!teacherStack.isEmpty()) {
            Teacher t = teacherStack.pop();

            if (t.getWorkBranch().equalsIgnoreCase(selectedSchool)) {
                System.out.println(t);
                found = true;
            }

            tempStack.push(t);
        }

        restoreStack(tempStack, teacherStack);

        if (!found) {
            System.out.println("No teachers found from this school.");
        }
    }

    public static void saveData() {
        try {
            PrintWriter pw = new PrintWriter("TeacherData.txt");

            while (!teacherStack.isEmpty()) {
                Teacher t = teacherStack.pop();
                pw.println(
                        t.getTeacherID() + ";" +
                        t.getName() + ";" +
                        t.getPhoneNumber() + ";" +
                        t.getWorkBranch() + ";" +
                        t.getPosition() + ";" +
                        t.getSubject());
                tempStack.push(t);
            }
            restoreStack(tempStack, teacherStack);
            pw.close();

        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    public static void restoreStack(Stack<Teacher> from, Stack<Teacher> to) {
        while (!from.isEmpty()) {
            to.push(from.pop());
        }
    }
    
    public static boolean login() {
        Stack<Admin> adminStack = new Stack<>();
        Stack<Admin> backup = new Stack<>();
        Scanner sc = new Scanner(System.in);

        try {
            Scanner in = new Scanner(new File("adminData.txt"));

            while (in.hasNextLine()) {
                StringTokenizer st = new StringTokenizer(in.nextLine(), ";");
                adminStack.push(new Admin(
                    st.nextToken(),
                    st.nextToken()));
                }
        } catch (Exception e) {
            System.out.println("Admin file not found");
            return false;
        }

        while (true) {
            System.out.println("\n==========================");
            System.out.print("     MRSM LOGIN SYSTEM");
            System.out.println("\n==========================");
            System.out.print("Enter username (0 to cancel): ");
            String username = sc.nextLine();
            if (username.equals("0")) return false;
            System.out.print("Enter password (0 to cancel): ");
            String password = sc.nextLine();
            if (password.equals("0")) return false;
            
            boolean success = false;
            while (!adminStack.isEmpty()) {
                Admin a = adminStack.pop();
                if (a.getUsername().equals(username) &&
                a.getPassword().equals(password)) {
                    success = true;
                }
                backup.push(a);
            }

            while (!backup.isEmpty()) {
                adminStack.push(backup.pop());
            }

            if (success) {
                JOptionPane.showMessageDialog(null, "Login successful!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null,
                    "Incorrect username or password. Try again.");
            }
        }
    }  

}