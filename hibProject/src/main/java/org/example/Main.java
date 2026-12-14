package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class Main {
    static void main() {

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(org.example.Laptop.class)
                .buildSessionFactory();

        Session session = sf.openSession();

//        Transaction transaction = session.beginTransaction();
//        session.persist(l1);
//        transaction.commit();

//        Query<Laptop> query = session.createQuery("from Laptop", Laptop.class);
//        Query<Laptop> query = session.createQuery("from Laptop where ram=16", Laptop.class);

//        String brand = "Asus";
//        Query<String> query = session.createQuery("select model from Laptop where brand like ?1", String.class);
//        query.setParameter(1, brand);
//        List<String> laptops  = query.getResultList();
//        System.out.println(laptops);

//        Laptop laptop = session.getReference(Laptop.class, 2);
//        System.out.println(laptop);

          session.close();

          Session session1 = sf.openSession();
          Laptop l2 = session1.getReference(Laptop.class, 2);
          System.out.println(l2);
          session1.close();

          sf.close();
    }
}











//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//import org.hibernate.query.Query;
//
//import java.util.List;
//
//public class Main {
//    static void main() {
//
//        SessionFactory sf = new Configuration()
//                .configure()
//                .addAnnotatedClass(org.example.Laptop.class)
//                .buildSessionFactory();
//
//        Session session = sf.openSession();
//
////        Transaction transaction = session.beginTransaction();
////        session.persist(l1);
////        transaction.commit();
//
////        Query<Laptop> query = session.createQuery("from Laptop", Laptop.class);
////        Query<Laptop> query = session.createQuery("from Laptop where ram=16", Laptop.class);
//
//          String brand = "Asus";
////        Query<Laptop> query = session.createQuery("select model from Laptop where brand like ?1", Laptop.class);
////        query.setParameter(1, brand);
////        List<Laptop> laptops  = query.getResultList();
////        System.out.println(laptops);
//
//        Query<String> query = session.createQuery("select model from Laptop where brand like ?1", String.class);
//        query.setParameter(1, brand);
//        List<String> laptops  = query.getResultList();
//        System.out.println(laptops);
//
//
//        session.close();
//        sf.close();
//    }
//}

















// session
//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//import java.util.Arrays;
//import java.util.List;
//
//public class Main {
//    static void main() {
//
//        Laptop l1 = new Laptop();
//        l1.setLid(1);
//        l1.setBrand("Asus");
//        l1.setModel("Rog");
//        l1.setRam(16);
//
//        Laptop l2 = new Laptop();
//        l2.setLid(2);
//        l2.setBrand("Dell");
//        l2.setModel("XPS");
//        l2.setRam(32);
//
//        Laptop l3 = new Laptop();
//        l3.setLid(3);
//        l3.setBrand("Thinkbook");
//        l3.setModel("notebook");
//        l3.setRam(8);
//
//        Alien a1 = new Alien();
//        a1.setAid(102);
//        a1.setAname("Sudanshu");
//        a1.setTech("Ocamal");
//
//        Alien a2 = new Alien();
//        a2.setAid(103);
//        a2.setAname("Abhishek");
//        a2.setTech("C/C++");
//
//        Alien a3 = new Alien();
//        a3.setAid(104);
//        a3.setAname("Prithwish");
//        a3.setTech("APEX");
//
//        a1.setLaptops(Arrays.asList(l1,l2));
//        a2.setLaptops(Arrays.asList(l2,l3));
//        a3.setLaptops(Arrays.asList(l1));
//
//        SessionFactory sf = new Configuration()
//                .configure()
//                .addAnnotatedClass(org.example.Alien.class)
//                .addAnnotatedClass(org.example.Laptop.class)
//                .buildSessionFactory();
//
//        Session session = sf.openSession();
//
//        Transaction transaction = session.beginTransaction();
//
//        session.persist(l1);
//        session.persist(l2);
////        session.persist(l3);
//
//        session.persist(a1);
////        session.persist(a2);
////        session.persist(a3);
//
//        transaction.commit();
//
//
//        session.close();
//
//        Session session1 = sf.openSession();
//
//        Alien a5 = session1.get(Alien.class, 102);
//        System.out.println(a5);
//
//        session1.close();
//
//        sf.close();
//
////        System.out.println(alien);
//    }
//}












//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//import java.util.Arrays;
//import java.util.List;
//
//public class Main {
//    static void main() {
//
//        Laptop l1 = new Laptop();
//        l1.setLid(1);
//        l1.setBrand("Asus");
//        l1.setModel("Rog");
//        l1.setRam(16);
//
//        Laptop l2 = new Laptop();
//        l2.setLid(2);
//        l2.setBrand("Dell");
//        l2.setModel("XPS");
//        l2.setRam(32);
//
//        Laptop l3 = new Laptop();
//        l3.setLid(3);
//        l3.setBrand("Thinkbook");
//        l3.setModel("notebook");
//        l3.setRam(8);
//
//        Alien a1 = new Alien();
//        a1.setAid(102);
//        a1.setAname("Sudanshu");
//        a1.setTech("Ocamal");
//
//        Alien a2 = new Alien();
//        a2.setAid(103);
//        a2.setAname("Abhishek");
//        a2.setTech("C/C++");
//
//        Alien a3 = new Alien();
//        a3.setAid(104);
//        a3.setAname("Prithwish");
//        a3.setTech("APEX");
//
//        a1.setLaptops(Arrays.asList(l1,l2));
//        a2.setLaptops(Arrays.asList(l2,l3));
//        a3.setLaptops(Arrays.asList(l1));
//
//        SessionFactory sf = new Configuration()
//                .configure()
//                .addAnnotatedClass(org.example.Alien.class)
//                .addAnnotatedClass(org.example.Laptop.class)
//                .buildSessionFactory();
//
//        Session session = sf.openSession();
//
//        Transaction transaction = session.beginTransaction();
//
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(l3);
//
//        session.persist(a1);
//        session.persist(a2);
//        session.persist(a3);
//
//        transaction.commit();
//
//        Alien a5 = session.get(Alien.class, 101);
//        System.out.println(a5);
//
//        session.close();
//        sf.close();
//
////        System.out.println(alien);
//    }
//}











//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//import java.util.Arrays;
//import java.util.List;
//
//public class Main {
//    static void main() {
//
//        Laptop l1 = new Laptop();
//        l1.setLid(1);
//        l1.setBrand("Asus");
//        l1.setModel("Rog");
//        l1.setRam(16);
//
//        Laptop l2 = new Laptop();
//        l2.setLid(2);
//        l2.setBrand("Dell");
//        l2.setModel("XPS");
//        l2.setRam(32);
//
//        Alien alien = new Alien();
//        alien.setAid(101);
//        alien.setAname("Navin");
//        alien.setTech("Java");
//        alien.setLaptops(Arrays.asList(l1,l2));
//
//        SessionFactory sf = new Configuration()
//                .configure()
//                .addAnnotatedClass(org.example.Alien.class)
//                .addAnnotatedClass(org.example.Laptop.class)
//                .buildSessionFactory();
//
//        Session session = sf.openSession();
//
//        Transaction transaction = session.beginTransaction();
//
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(alien);
//
//        transaction.commit();
//
//        Alien a2 = session.get(Alien.class, 101);
//        System.out.println(a2);
//
//        session.close();
//        sf.close();
//
////        System.out.println(alien);
//    }
//}








//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//public class Main {
//    static void main() {
//
//        Laptop l1 = new Laptop();
//        l1.setBrand("Asus");
//        l1.setModel("Rog");
//        l1.setRam(16);
//
//
//        Alien alien = new Alien();
//        alien.setAid(101);
//        alien.setAname("Navin");
//        alien.setTech("Java");
//        alien.setLaptop(l1);
//
//        SessionFactory sf = new Configuration()
//                            .configure()
//                            .addAnnotatedClass(org.example.Alien.class)
//                            .buildSessionFactory();
//
//        Session session = sf.openSession();
//
//        Transaction transaction = session.beginTransaction();
//
//        session.persist(alien);
//
//        transaction.commit();
//
//        Alien a2 = session.get(Alien.class, 101);
//        System.out.println(a2);
//
//        session.close();
//        sf.close();
//
////        System.out.println(alien);
//    }
//}








//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//public class Main {
//    static void main() {
//        Student s1 = new Student();
////        s1.setName("Dummy User");
////        s1.setRollNo(99);
////        s1.setAge(6);
//
//        SessionFactory sf = new Configuration()
//                .configure()
//                .addAnnotatedClass(org.example.Student.class)
//                .buildSessionFactory();
//
//        Session session = sf.openSession();
//
//        s1 = session.get(Student.class, 4700);
//        Transaction transaction = session.beginTransaction();
//
////        session.merge(s1); // insert data into
//        session.remove(s1); // delate the row
//
//        transaction.commit();
//        session.close();
//        sf.close();
//
//        System.out.println(s1);
//    }
//}









//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//public class Main {
//    static void main() {
//        Student s1 = new Student();
////        s1.setName("Dummy User");
////        s1.setRollNo(99);
////        s1.setAge(6);
//
//        SessionFactory sf = new Configuration()
//                .configure()
//                .addAnnotatedClass(org.example.Student.class)
//                .buildSessionFactory();
//
//        Session session = sf.openSession();
//
//        s1 = session.get(Student.class, 4700);
//        Transaction transaction = session.beginTransaction();
//
////        session.merge(s1); // insert data into
//        session.remove(s1); // delate the row
//
//        transaction.commit();
//        session.close();
//        sf.close();
//
//        System.out.println(s1);
//    }
//}















//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    static void main() {
//        Student s1 = new Student();
////        s1.setName("Dummy User");
////        s1.setRollNo(99);
////        s1.setAge(6);
//
//        SessionFactory sf = new Configuration()
//                                .configure()
//                                .addAnnotatedClass(org.example.Student.class)
//                                .buildSessionFactory();
//
//        Session session = sf.openSession();
//        Transaction transaction = session.beginTransaction();
//
//        session.merge(s1); // insert data into
//
//        transaction.commit();
//        session.close();
//        sf.close();
//
//        System.out.println(s1);
//    }
//}






//  select
//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    static void main() {
//        Student s1 = new Student();
//        s1.setName("Suman mandal");
//        s1.setRollNo(321);
//        s1.setAge(27);
//
//
////        Configuration cfg = new Configuration();
////        cfg.configure(); // to load XML
////        cfg.addAnnotatedClass(org.example.Student.class);
////
////        SessionFactory sf = cfg.buildSessionFactory();
//
//        SessionFactory sf = new Configuration()
//                .addAnnotatedClass(org.example.Student.class)
//                .configure()
//                .buildSessionFactory();
//
//        Session session = sf.openSession();
//        Student s2 = session.get(Student.class, 102);
//
////        Transaction transaction = session.beginTransaction();
////          Due to fetching purpose transaction is not required
//
////        session.persist(s2);
//
////        transaction.commit();
//        session.close();
//        sf.close();
//
//        System.out.println(s2);
//        System.out.println(s2.getAge());
//    }
//}













//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    static void main() {
//        Student s1 = new Student();
//        s1.setName("Suman mandal");
//        s1.setRollNo(321);
//        s1.setAge(27);
//
////        Configuration cfg = new Configuration();
////        cfg.configure(); // to load XML
////        cfg.addAnnotatedClass(org.example.Student.class);
////
////        SessionFactory sf = cfg.buildSessionFactory();
//
//        SessionFactory sf = new Configuration()
//                                .addAnnotatedClass(org.example.Student.class)
//                                .configure()
//                                .buildSessionFactory();
//
//        Session session = sf.openSession();
//
//        Transaction transaction = session.beginTransaction();
//
//        session.persist(s1);
//
//        transaction.commit();
//        session.close();
//        sf.close();
//
//        System.out.println(s1);
//    }
//}








//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    static void main() {
//        Student s1 = new Student();
//        s1.setName("Nikhil");
//        s1.setRollNo(420);
//        s1.setAge(90);
//
//        Configuration cfg = new Configuration();
//        cfg.configure(); // to load XML
//        cfg.addAnnotatedClass(org.example.Student.class);
//
//        SessionFactory sf = cfg.buildSessionFactory();
//        Session session = sf.openSession();
//
//        Transaction transaction = session.beginTransaction();
//
//        session.persist(s1);
//
//        transaction.commit();
//
//        System.out.println(s1);
//    }
//}









//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.cfg.Configuration;
//
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    static void main() {
//        Student s1 = new Student();
//        s1.setName("Navin");
//        s1.setRollNo(101);
//        s1.setAge(30);
//
//        Configuration cfg = new Configuration();
//
//        SessionFactory sf = cfg.buildSessionFactory();
//        Session session = sf.openSession();
//
//        session.persist(s1);
//
//        System.out.println(s1);
//    }
//}
