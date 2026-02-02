package event.planning.management;

import com.event.dao.UserDAO;

public class EVENTPLANNINGMANAGEMENT {

    public static void main(String[] args) {
        // 1. Create an instance of our "Brain" (The DAO)
        UserDAO userDao = new UserDAO();
        
        System.out.println("--- Starting Registration Test ---");
        
        // 2. Try to register a test user
        // Arguments: Username, Password, Email
        boolean success = userDao.registerUser("JosephRandy", "kca2026", "randy@student.kca.ac.ke");
        
        // 3. Check if it worked
        if (success) {
            System.out.println("SUCCESS: User was saved to MySQL Workbench!");
        } else {
            System.out.println("FAILED: Check your DatabaseConfig.java or Workbench connection.");
        }
    }
}
