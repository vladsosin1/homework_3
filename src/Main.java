public class Main {
    public static void main(String[] args){

        Student student_1 = new Student();

        student_1.performance = "Удовлетворительно";
        student_1.course = "2";

        System.out.println("\nДанные до перевода");
        student_1.printCollegeInfo();

        System.out.println("\nПроизводим перевод студента");
        Student.changeCollege("Технический колледж");

        student_1.performance = "Отлично";
        student_1.course = "3";

        System.out.println("\nДанные после перевода");
        student_1.printCollegeInfo();

        System.out.println("\nИтог: студент улучшил успеваемость!");
    }
}