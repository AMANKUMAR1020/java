package Revision.Singleton;



public class Singleton {
    private static class DatabaseConnectionHolder {
        private static final DatabaseConnection INSTANCE = new DatabaseConnection();
    }

//    private DatabaseConnection() {
//        // Private constructor to prevent instantiation from other classes
//    }

    public static DatabaseConnection getInstance() {
        return DatabaseConnectionHolder.INSTANCE;
    }

    public static void execute() {
        DatabaseConnection dbConn1 = getInstance();
        DatabaseConnection dbConn2 = getInstance();

        if (dbConn1 == dbConn2) {
            System.out.println("These are equal");
        }
    }

    static class MySql {
        public MySql() {
            System.out.println("This is MySql Constructor");
        }
    }

    static class DatabaseConnection {
        private MySql mySql;

        private DatabaseConnection() {
            mySql = new MySql();
        }

        public MySql getMySqlInstance() {
            return mySql;
        }
    }
}








//package Revision.Singleton;
//
//class MySql{
//    public MySql(){
//        System.out.println("This is MySql Constructor");
//    }
//}
//
//class DatabaseConnection{
//    MySql mySql = null;
//
//    public DatabaseConnection(){
//        mySql = new MySql();
//    }
//
//    public MySql getInstance(){
//        if(Object.instanceOf(mySql) == null){
//            mySql = new MySql();
//        }
//        return mySql;
//    }
//}
//
//public class Singleton {
//    DatabaseConnection dbConn1 = new DatabaseConnection();
//    DatabaseConnection dbConn2 = new DatabaseConnection();
//
//    if(dbConn1.getInstance() == dbConn2.getInstance()){
//       System.out.println("These are equal");
//    }
//}
