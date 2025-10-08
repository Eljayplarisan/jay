
package Main;


import authentication.authentication;
import custumerDashboard.customerDashboard;
import java.util.Scanner;

public class Main {
    
    public static Scanner inp = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        authentication au = new authentication();
        
         System.out.println("====WELCOME TO MY SYSTEM====");
         System.out.println("1.Login");
         System.out.println("2.Register");
         System.out.println("3.Exit");
    
         
         System.out.println("Choose an option: ");
         int option = inp.nextInt();
         inp.nextLine();
         
         
         switch(option){
         
             case 1:
                 au.login();
                 break;
             
             case 2:
                 au.register();
                 break;
         
         }  
       
    }
    
    public static void logindashboard(){
        
        
        String response;
        do{
            System.out.println("WELCOME TO MY SYSTEM");
            System.out.println("1. Add User");
            System.out.println("2. View User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Approve");
            System.out.println("6. Exit");

            System.out.print("\nChoose an option: ");
            int option = inp.nextInt();
            inp.nextLine();

            customerDashboard cd = new customerDashboard();

            switch(option){

                case 1:
                   cd.addCustomer();
                    break;

                case 2:
                    cd.viewCustomer();
                    break;

                case 3:
                    cd.viewCustomer();
                    cd.updateCostumer();
                    break;

                case 4:
                    cd.viewCustomer();
                    cd.deleteCostumer();
                    break;
                    
                case 5:
                    cd.viewCustomer();
                    cd.approveuser();
                    break;
                    
                case 6:
                    main(null);
                    break;
            }
            
            System.out.print("Do you want to continue (yes / no): ");
            response = inp.nextLine();
        }while(response.equals("yes"));
}

}

 