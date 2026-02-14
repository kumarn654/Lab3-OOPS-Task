package Tasks;

public class CourseClass {
    String CourseCode;
    String CourseName;
    int CreditHours;

    void DisplayCourse(){
        System.out.println("The Course name is:"+CourseName+" The Course Code is:"+CourseCode+" The Credit Hours of Course is:"+CreditHours);
    }
    CourseClass(String CourseCode, String CourseName, int CreditHours){
        this.CourseCode = CourseCode;
        this.CourseName = CourseName;
        this.CreditHours= CreditHours;
    }

    public static void main(String[] args) {
        // parametrized Constructor has been called
        CourseClass obj = new CourseClass("MT-1003","Multivariable Calculus",3);
        CourseClass obj2 = new CourseClass("PF-1509","Programming Fundamentals",3);
        obj.DisplayCourse();
        obj2.DisplayCourse();
    }
}
