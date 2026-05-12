public class Teacher {
    // Attributes
    private String teacherID;
    private String name;
    private String phoneNumber;
    private String workBranch;
    private String position;
    private String subject;

    public Teacher(){}
    
    public Teacher(String teacherID, String name, String phoneNumber, String workBranch, 
                    String position, String subject) {
        this.teacherID = teacherID;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.workBranch = workBranch;
        this.position = position;
        this.subject = subject;
    }
    
    // Getters
    public String getTeacherID(){return teacherID;}
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getWorkBranch() { return workBranch; }
    public String getPosition() { return position; }
    public String getSubject() { return subject; }
    
    //setter
    public void setName(String name) { this.name = name; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setWorkBranch(String workBranch) { this.workBranch = workBranch; }
    public void setPosition(String position) { this.position = position; }
    public void setSubject(String subject) { this.subject = subject; }
    
    //toString
    public String toString() {
        return  "\nTeacher ID: " + teacherID +
                "\nName: " + name +
                "\nPhone Number: " + phoneNumber +
                "\nWork Branch: " + workBranch +
                "\nPosition: " + position +
                "\nSubject: " + subject;
    }
}