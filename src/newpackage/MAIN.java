
package newpackage;
import java.util.Scanner;

public class MAIN {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
                
        Travel_agency agency = new Travel_agency();
        Admin admin = new Admin();
        Employe employe = new Employe();
        
        
        Tour t1 = new Tour(1,"umrah","jaddeh",789000,"clock tower",40,20);
        Tour t2 = new Tour(2,"grece","brazee santroni",345600,"atlas",15,11);
        Tour t3 = new Tour(03,"iland","maldive ",257000,"shimlaresort",50,30);
        Booking b1 = new Booking(1,1,"hasnian","01311323332");
        Booking b2 = new Booking(2,3,"ali","01356632");
        
        
        
        
        
        agency.addtour(t1);
        agency.addtour(t2);
        agency.addtour(t3);
        agency.addbooking(b1);
        agency.addbooking(b2);
        
        
        int password=007;
        int password_in;
        int choice;
         do {

            System.out.println("\n===== TRAVEL AGENCY =====");
            System.out.println("1. ADMIN");
            System.out.println("2. EMPLOYEE");
            System.out.println("3. EXIT");

            choice = input.nextInt();
            
            if (choice==1){
                
                System.out.println("enter admin password");
                password_in =input.nextInt();
                if(password == password_in){
                    ///System.out.println("ADMIN MODE ");
                    //////SHOW ADMIN 
                    admin.login();
                    admin.menu(agency);
                }
                else {
                    System.out.println("WRONG PASSSWORD");
                }
            }
            if(choice==2){
                System.out.println("ENTER EMPLOYE PASSWORD");
                password_in=input.nextInt();
                if(password==password_in){
                    System.out.println("EMPLOYE MODE");
                    employe.menu(agency);
                    ///////SHOW EMPLOYE MENU
                }
                else{
                    System.out.println("WRONG PASSWORD");
                }
            }
            if(choice==3){
                System.out.println("EXITING THE PROGRAM");  
            }          
            }while(choice!=3);
            
        
//        System.out.println("ALL TOURS");
//        agency.viewtour();
//        
//        System.out.println("SEARCH TOUR ");
//        agency.searchtour(2);
//        
//        System.out.println("REMOVE TOUR");
//        agency.removetour(1);
//        
//        System.out.println("TOUR AFTER REMOVING");
//        agency.viewtour();
//        
//       Booking b1 = new Booking(101,1,"hasnian","01311323332");
//       agency.addbooking(b1);
//       
//       System.out.println("");
//       agency.viewbooking();
//       
//        System.out.println("SEARCH BOOKING");
//        agency.searchbooking(101);
//        
//        ////////////loginsss//////////
//        User u1 = new Admin();
//        User u2 = new Employe();
//        u1.login();
//        u2.login();
//        
//        
//    
     
    }
}
