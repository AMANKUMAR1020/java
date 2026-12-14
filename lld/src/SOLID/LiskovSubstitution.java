package SOLID;

interface Courses{
   public  void course();
}

interface Games{
    public void football();
}

class StudentTypeA implements Courses, Games{
    @Override
    public void course(){
        System.out.println("Student_Type_A choose course");
    }

    @Override
    public void football(){
        System.out.println("Student_Type_A choose football");
    }
}

class StudentTypeB implements  Games{
    @Override
    public void football(){
        System.out.println("Student_Type_B choose football");
    }
}

public class LiskovSubstitution {
    public void start(){
        StudentTypeA studentTypeA = new StudentTypeA();
        StudentTypeB studentTypeB = new StudentTypeB();
        studentTypeA.course();
        studentTypeA.football();
        studentTypeB.football();
    }
}
