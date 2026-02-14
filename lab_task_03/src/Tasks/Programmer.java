package Tasks;

public class Programmer {
    int Id;
    String Name;
    String ProgrammingLanguage;
    int ProblemSolved;


    void UpdateProblem(){
        ProblemSolved++;
    }
     Programmer(int Id,String Name,String ProgrammingLanguage,int ProblemSolved){
        this.Id = Id;
        this.Name = Name;
        this.ProgrammingLanguage = ProgrammingLanguage;
        this.ProblemSolved = ProblemSolved;
    }
    void DisplayDetails(){
        System.out.println("The ID of programmer is:"+Id);
        System.out.println("The Name of Programmer is:"+Name);
        System.out.println("Programmer Preferred Programming language is:"+ProgrammingLanguage);
        System.out.println("The Number of Problem Solve by Programmer is:"+ProblemSolved);
    }

    public static void main(String[] args) {
        Programmer P = new Programmer(24, "Nikhil" , "Java" ,150);
        P.UpdateProblem();
        P.DisplayDetails();
    }
}
