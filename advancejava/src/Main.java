//public class Main {
//    public static void main(String[] args) {
////        QuestionService service = new QuestionService();
////         service.playQuiz();
//        System.out.println("Hi All");
//    }
//}


//import java.util.ArrayList;
//import java.util.List;
//import java.util.Arrays;
//import java.util.Random;
//
//public class Main {
//    public static void main(String[] args) {
//        List<Integer> nums = new ArrayList<>(1000);
//        Random ran = new Random();
//        for(int i=0; i<=10000; i++){
//            nums.add(ran.nextInt(100));
//        }
//        // System.out.println(nums);
//
//        long startSeg1 = System.currentTimeMillis();
//        int sum1 = nums.stream()
//                .map(i -> i*2)
//                .reduce(0, (c,e) -> c+e);
//        long endSeg1 = System.currentTimeMillis();
//
//        System.out.println(sum1 + " " + (endSeg1 - startSeg1));
//
//        long startSeg2 = System.currentTimeMillis();
////        int sum2 = nums.stream()
////                .map(i -> i*2)
////                .mapToInt(i -> i)
////                .sum();
//        int sum2 = nums.parallelStream() // parallel Stream take more time then stream()
//                .map(i -> i*2)
//                .mapToInt(i -> i)
//                .sum();
//
//        long endSeg2 = System.currentTimeMillis();
//
//        System.out.println(sum2 + " " + (endSeg2 - startSeg2));
//
//    }
//}







//l-110 Parallal Stream

//import java.util.ArrayList;
//import java.util.List;
//import java.util.Arrays;
//import java.util.Random;
//
//public class Main {
//    public static void main(String[] args) throws InterruptedException{
//        List<Integer> nums = new ArrayList<>(10000);
//        Random ran = new Random();
//        for(int i=0; i<=10_000; i++){
//            nums.add(ran.nextInt(100));
//        }
//        // System.out.println(nums);
//
//        long startSeg1 = System.currentTimeMillis();
//        int sum1 = nums.stream()
//                .map(i -> {
//                    try{
//                        Thread.sleep(1);
//                    }catch (InterruptedException e){
//                        System.out.println(e);
//                    }
//                    return i * 2;
//                })
//                .reduce(0, (c,e) -> c+e);
//        long endSeg1 = System.currentTimeMillis();
//
//        System.out.println(sum1 + " " + (endSeg1 - startSeg1));
//
//        long startSeg2 = System.currentTimeMillis();
//        int sum2 = nums.parallelStream() // here it take less time because all operation are done in parallel to save time
//                .map(i -> {
//                    try{
//                        Thread.sleep(1);
//                    }catch (InterruptedException e){
//                        System.out.println(e);
//                    }
//                    return i * 2;
//                })
//                .mapToInt(i -> i)
//                .sum();
//
//        long endSeg2 = System.currentTimeMillis();
//
//        System.out.println(sum2 + " " + (endSeg2 - startSeg2));
//
//    }
//}




////l-111 Optional class in java
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Arrays;
//import java.util.Random;
//import java.util.Optional;
//
//public class Main {
//    public static void main(String[] args){
//        List<String> names  = Arrays.asList("Navin", "Laxmi", "John", "Kishor");
//
////        Optional<String> name = names.stream()
////                .filter(str -> str.contains("x"))
////                .findFirst(); // it required Optional beacse it can return null or value;
////        System.out.println(name.orElse("Not Found"));
////        System.out.println(name);
//
//        String name = names.stream()
//                .filter(str -> str.contains("x"))
//                .findFirst()
//                .orElse("Not Found");
//
//        System.out.println(name);
//
//    }
//}




////l-112 Method Reference
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Arrays;
//import java.util.Random;
//import java.util.Optional;
//
//public class Main {
//    public static void main(String[] args){
//        List<String> names = Arrays.asList("Navin", "Laxmi", "John", "Kishor");
////        List<String> uName = names.stream()
////                                   .map(name -> name.toUpperCase())
////                                   .toList(); // stream to list
//        List<String> uName = names.stream()
//                .map(String::toUpperCase) // each element called call "toUpperCase" also element belong to "String class"
//                .toList();
//        System.out.println(names);
//        System.out.println(uName);
////        uName.forEach(System.out::println); // both is same "System.out.println(uName);"
//    }
//}










//l-113 Constructor Reference
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Random;
import java.util.Optional;

class  Student{
    private String name;
    private Integer age;

    public Student(){

    }
    public Student(String name){
        this.name = name;
    }
    public void setName(String name){
        this.name = name;
    }
    public Integer getAge(){
        return this.age;
    }
    public void setAge(Integer age){
        this.age = age;
    }
    @Override
    public String toString(){
        return "Strudents { name= "+name+", age= "+age+ "}";
    }
}
public class Main {
    public static void main(String[] args){
        List<String> names = Arrays.asList("Navin", "Laxmi", "John", "Kishor");
        List<Student> students = new ArrayList<>();

//        for(String name : names){
//            students.add(new Student(name));
//        }
//        System.out.println(students);

//        students = names.stream()
//                        .map(name -> new Student(name))
//                        .toList();
//        System.out.println(students);

        students = names.stream()
                .map(Student::new)// this is called constructor reference ( creating new object of that class)
                .toList();
        System.out.println(students);


    }
}
