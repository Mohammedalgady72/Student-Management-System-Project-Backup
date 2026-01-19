import java.util.Scanner;

/**
 * مشروع مادة هياكل البيانات
 * نظام إدارة الطلاب باستخدام هياكل بيانات متعددة
 *
 * الطالب: [محمد يحيى علي عبدالله القاضي]
 *  * الطالب: [هاشم محمد مطهر الخالد]
 * تحت اشراف : الدكتورة[سعاد الجعيد]
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("*************************************");
        System.out.println("*   مشروع هياكل البيانات - Java    *");
        System.out.println("*     نظام إدارة الطلاب           *");
        System.out.println("*************************************");

        StudentManager manager = new StudentManager();
        Scanner input = new Scanner(System.in);

        while (true) {
            showMenu();
            System.out.print("اختر رقم العملية: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    manager.addNewStudent();
                    break;
                case 2:
                    manager.showAllStudents();
                    break;
                case 3:
                    manager.searchStudent();
                    break;
                case 4:
                    manager.updateStudent();
                    break;
                case 5:
                    manager.deleteStudent();
                    break;
                case 6:
                    manager.useStackExample();
                    break;
                case 7:
                    manager.testSearchAlgorithms();
                    break;
                case 8:
                    System.out.println("تم إنهاء البرنامج. شكراً!");
                    input.close();
                    return;
                default:
                    System.out.println("رقم غير صحيح! حاول مرة أخرى .");
            }
        }
    }

    static void showMenu() {
        System.out.println("\n======= القائمة الرئيسية =======");
        System.out.println("1. إضافة طالب جديد");
        System.out.println("2. عرض جميع الطلاب");
        System.out.println("3. البحث عن طالب");
        System.out.println("4. تعديل بيانات طالب");
        System.out.println("5. حذف طالب");
        System.out.println("6. مثال على استخدام الستاك");
        System.out.println("7. تجربة خوارزميات البحث");
        System.out.println("8. خروج");
        System.out.println("================================");
    }
}