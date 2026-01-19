import java.util.Scanner;

/**
 * النظام الرئيسي لإدارة الطلاب
 * يستخدم عدة هياكل بيانات:
 * 1. القائمة المرتبطة (Linked List)
 * 2. المصفوفة (Array)
 * 3. الستاك (Stack)
 */
public class StudentManager {
    private Student firstStudent;    // أول طالب في القائمة
    private Student lastStudent;     // آخر طالب في القائمة
    private Student[] studentArray;  // مصفوفة لتخزين الطلاب
    private int studentCount;        // عدد الطلاب الحالي
    private Scanner scanner;

    // Constructor
    public StudentManager() {
        firstStudent = null;
        lastStudent = null;
        studentArray = new Student[100];  // مصفوفة بسعة 100
        studentCount = 0;
        scanner = new Scanner(System.in);

        // إضافة بعض الطلاب للاختبار
        addSampleData();
    }

    // إضافة بيانات تجريبية
    private void addSampleData() {
        addStudentToList("2021001", "محمد أحمد", "علوم حاسب", 3.75);
        addStudentToList("2021002", "سارة خالد", "هندسة", 3.90);
        addStudentToList("2021003", "علي محمد", "رياضيات", 3.20);
        addStudentToList("2021004", "فاطمة عبدالله", "فيزياء", 3.85);
        addStudentToList("2021005", "خالد سعيد", "كيمياء", 3.45);

        System.out.println("تم إضافة بيانات تجريبية للاختبار");
    }

    // 1. إضافة طالب جديد
    public void addNewStudent() {
        System.out.println("\n--- إضافة طالب جديد ---");

        System.out.print("أدخل رقم الطالب: ");
        String id = scanner.nextLine();

        // التحقق من عدم تكرار الرقم
        if (findStudentById(id) != null) {
            System.out.println("خطأ: رقم الطالب موجود مسبقاً!");
            return;
        }

        System.out.print("أدخل اسم الطالب: ");
        String name = scanner.nextLine();

        System.out.print("أدخل القسم: ");
        String dept = scanner.nextLine();

        System.out.print("أدخل المعدل: ");
        double avg;
        try {
            avg = scanner.nextDouble();
            scanner.nextLine();  // تنظيف buffer
        } catch (Exception e) {
            System.out.println("قيمة غير صحيحة للمعدل!");
            scanner.nextLine();
            return;
        }

        // إضافة الطالب للقائمة المرتبطة
        addStudentToList(id, name, dept, avg);

        System.out.println("✓ تم إضافة الطالب بنجاح!");
    }

    // إضافة طالب للقائمة المرتبطة
    private void addStudentToList(String id, String name, String dept, double avg) {
        Student newStudent = new Student(id, name, dept, avg);

        // إذا كانت القائمة فارغة
        if (firstStudent == null) {
            firstStudent = newStudent;
            lastStudent = newStudent;
        } else {
            // إضافة في النهاية
            lastStudent.setNextStudent(newStudent);
            newStudent.setPrevStudent(lastStudent);
            lastStudent = newStudent;
        }

        // إضافة للمصفوفة أيضاً
        if (studentCount < studentArray.length) {
            studentArray[studentCount] = newStudent;
            studentCount++;
        }
    }

    // 2. عرض جميع الطلاب
    public void showAllStudents() {
        System.out.println("\n--- قائمة جميع الطلاب ---");

        if (firstStudent == null) {
            System.out.println("لا يوجد طلاب مسجلين.");
            return;
        }

        System.out.println("+------------+----------------------+---------------+--------+");
        System.out.println("| رقم الطالب | الاسم                | القسم         | المعدل |");
        System.out.println("+------------+----------------------+---------------+--------+");

        // التنقل عبر القائمة المرتبطة
        Student current = firstStudent;
        int counter = 0;

        while (current != null) {
            current.displayInfo();
            current = current.getNextStudent();
            counter++;
        }

        System.out.println("+------------+----------------------+---------------+--------+");
        System.out.println("إجمالي عدد الطلاب: " + counter);
    }

    // 3. البحث عن طالب
    public void searchStudent() {
        System.out.println("\n--- البحث عن طالب ---");
        System.out.println("1. البحث برقم الطالب");
        System.out.println("2. البحث بالاسم");
        System.out.print("اختر طريقة البحث: ");

        int choice = scanner.nextInt();
        scanner.nextLine();  // تنظيف buffer

        switch (choice) {
            case 1:
                searchById();
                break;
            case 2:
                searchByName();
                break;
            default:
                System.out.println("خيار غير صحيح!");
        }
    }

    private void searchById() {
        System.out.print("أدخل رقم الطالب: ");
        String id = scanner.nextLine();

        Student found = findStudentById(id);

        if (found != null) {
            System.out.println("\nتم العثور على الطالب:");
            System.out.println("+------------+----------------------+---------------+--------+");
            System.out.println("| رقم الطالب | الاسم                | القسم         | المعدل |");
            System.out.println("+------------+----------------------+---------------+--------+");
            found.displayInfo();
            System.out.println("+------------+----------------------+---------------+--------+");
        } else {
            System.out.println("لم يتم العثور على طالب بهذا الرقم.");
        }
    }

    private void searchByName() {
        System.out.print("أدخل اسم الطالب: ");
        String name = scanner.nextLine();

        System.out.println("\nنتائج البحث:");
        System.out.println("+------------+----------------------+---------------+--------+");

        Student current = firstStudent;
        boolean found = false;

        while (current != null) {
            if (current.getName().toLowerCase().contains(name.toLowerCase())) {
                current.displayInfo();
                found = true;
            }
            current = current.getNextStudent();
        }

        System.out.println("+------------+----------------------+---------------+--------+");
        if (!found) {
            System.out.println("لم يتم العثور على طالب بهذا الاسم.");
        }
    }

    // البحث عن طالب بالرقم
    private Student findStudentById(String id) {
        Student current = firstStudent;

        while (current != null) {
            if (current.getStudentId().equals(id)) {
                return current;
            }
            current = current.getNextStudent();
        }
        return null;
    }

    // 4. تعديل بيانات طالب
    public void updateStudent() {
        System.out.println("\n--- تعديل بيانات طالب ---");
        System.out.print("أدخل رقم الطالب للتعديل: ");
        String id = scanner.nextLine();

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("لم يتم العثور على الطالب.");
            return;
        }

        System.out.println("\nالبيانات الحالية:");
        student.displayInfo();

        System.out.println("\nأدخل البيانات الجديدة:");
        System.out.print("الاسم (" + student.getName() + "): ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            student.setName(newName);
        }

        System.out.print("القسم (" + student.getDepartment() + "): ");
        String newDept = scanner.nextLine();
        if (!newDept.isEmpty()) {
            student.setDepartment(newDept);
        }

        System.out.print("المعدل (" + student.getAverage() + "): ");
        String avgInput = scanner.nextLine();
        if (!avgInput.isEmpty()) {
            try {
                double newAvg = Double.parseDouble(avgInput);
                student.setAverage(newAvg);
            } catch (NumberFormatException e) {
                System.out.println("لم يتم تغيير المعدل (قيمة غير صحيحة)");
            }
        }

        System.out.println("✓ تم تعديل البيانات بنجاح!");
    }

    // 5. حذف طالب
    public void deleteStudent() {
        System.out.println("\n--- حذف طالب ---");
        System.out.print("أدخل رقم الطالب للحذف: ");
        String id = scanner.nextLine();

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("لم يتم العثور على الطالب.");
            return;
        }

        // التأكيد على الحذف
        System.out.print("هل أنت متأكد من حذف الطالب " + student.getName() + "؟ (نعم/لا): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("نعم")) {
            removeStudentFromList(student);
            removeStudentFromArray(id);
            System.out.println("✓ تم حذف الطالب بنجاح!");
        } else {
            System.out.println("تم إلغاء عملية الحذف.");
        }
    }

    private void removeStudentFromList(Student student) {
        // إذا كان الطالب هو الأول
        if (student.getPrevStudent() == null) {
            firstStudent = student.getNextStudent();
            if (firstStudent != null) {
                firstStudent.setPrevStudent(null);
            }
        }
        // إذا كان الطالب هو الأخير
        else if (student.getNextStudent() == null) {
            lastStudent = student.getPrevStudent();
            lastStudent.setNextStudent(null);
        }
        // إذا كان في المنتصف
        else {
            Student prev = student.getPrevStudent();
            Student next = student.getNextStudent();
            prev.setNextStudent(next);
            next.setPrevStudent(prev);
        }
    }

    private void removeStudentFromArray(String id) {
        for (int i = 0; i < studentCount; i++) {
            if (studentArray[i].getStudentId().equals(id)) {
                // نقل العناصر لملء الفراغ
                for (int j = i; j < studentCount - 1; j++) {
                    studentArray[j] = studentArray[j + 1];
                }
                studentArray[studentCount - 1] = null;
                studentCount--;
                break;
            }
        }
    }

    // 6. مثال على استخدام الستاك
    public void useStackExample() {
        System.out.println("\n--- مثال على استخدام الستاك ---");

        // إنشاء ستاك بسيط
        String[] stack = new String[5];
        int top = -1;

        // إضافة عناصر للستاك
        System.out.println("إضافة عناصر للستاك:");
        stack[++top] = "عملية 1: تسجيل دخول";
        stack[++top] = "عملية 2: إضافة طالب";
        stack[++top] = "عملية 3: تعديل بيانات";
        stack[++top] = "عملية 4: طباعة تقرير";

        System.out.println("العناصر في الستاك (من الأعلى):");
        for (int i = top; i >= 0; i--) {
            System.out.println("  - " + stack[i]);
        }

        // إزالة عنصر من الأعلى
        System.out.println("\nإزالة العنصر العلوي: " + stack[top--]);

        System.out.println("\nالستاك بعد الإزالة:");
        for (int i = top; i >= 0; i--) {
            System.out.println("  - " + stack[i]);
        }
    }

    // 7. تجربة خوارزميات البحث
    public void testSearchAlgorithms() {
        System.out.println("\n--- مقارنة خوارزميات البحث ---");

        if (studentCount == 0) {
            System.out.println("لا يوجد بيانات للبحث.");
            return;
        }

        System.out.print("أدخل اسم للبحث : ");
        scanner.nextLine();  // تنظيف buffer
        String searchName = scanner.nextLine();

        System.out.println("\n1. البحث الخطي (Linear Search):");
        long startTime = System.nanoTime();
        linearSearch(searchName);
        long endTime = System.nanoTime();
        System.out.println("الوقت المستغرق: " + (endTime - startTime) + " نانوثانية");

        System.out.println("\n2. البحث في القائمة المرتبطة:");
        startTime = System.nanoTime();
        linkedListSearch(searchName);
        endTime = System.nanoTime();
        System.out.println("الوقت المستغرق : " + (endTime - startTime) + " نانوثانية");
    }

    private void linearSearch(String name) {
        boolean found = false;
        for (int i = 0; i < studentCount; i++) {
            if (studentArray[i].getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("  - " + studentArray[i].getStudentId() + ": " +
                        studentArray[i].getName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("  لم يتم العثور على نتائج");
        }
    }

    private void linkedListSearch(String name) {
        Student current = firstStudent;
        boolean found = false;

        while (current != null) {
            if (current.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("  - " + current.getStudentId() + ": " + current.getName());
                found = true;
            }
            current = current.getNextStudent();
        }

        if (!found) {
            System.out.println("  لم يتم العثور على نتائج");
        }
    }
}