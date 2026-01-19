/**
 * فئة تمثل طالب في النظام
 * كل طالب هو عبارة عن عقدة (Node) تحتوي على:
 * - بيانات الطالب
 * - مؤشر للطالب التالي (للقائمة المرتبطة)
 * - مؤشر للطالب السابق (للقائمة المزدوجة)
 */
public class Student {
    private String studentId;     // رقم الطالب
    private String name;          // اسم الطالب
    private String department;    // القسم
    private double average;       // المعدل
    private Student nextStudent;  // رابط للطالب التالي
    private Student prevStudent;  // رابط للطالب السابق

    // Constructor لإنشاء طالب جديد
    public Student(String id, String name, String dept, double avg) {
        this.studentId = id;
        this.name = name;
        this.department = dept;
        this.average = avg;
        this.nextStudent = null;
        this.prevStudent = null;
    }

    // Methods get و set للبيانات
    public String getStudentId() { return studentId; }
    public void setStudentId(String id) { this.studentId = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String dept) { this.department = dept; }

    public double getAverage() { return average; }
    public void setAverage(double avg) { this.average = avg; }

    public Student getNextStudent() { return nextStudent; }
    public void setNextStudent(Student next) { this.nextStudent = next; }

    public Student getPrevStudent() { return prevStudent; }
    public void setPrevStudent(Student prev) { this.prevStudent = prev; }

    // طريقة لعرض معلومات الطالب
    public void displayInfo() {
        System.out.println("+-------------+----------------------+---------------+--------+");
        System.out.printf("| %-10s | %-20s | %-13s | %-6.2f |\n",
                studentId, name, department, average);
    }
}