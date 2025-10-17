public class Student {
    public String performance;         // успеваемость
    public String course;                 // курс

    public static String college = "Строительный колледж";  // учеб. учереждение

    public void printCollegeInfo (){
        System.out.println("Учебное учереждение: " + college);
        System.out.println("Успеваемость: " + performance);
        System.out.println("Курс: " + course);
    }

    public static void changeCollege(String newCollege){
        college = newCollege;
        System.out.println("Перевод в другое учебное учереждение в " + newCollege);
    }
}
