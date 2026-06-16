package newpackage;
import java.util.Scanner;
public class Employe extends User {
    
    
    
    @Override
    public void login(){
        System.out.println("EMPLOYE LOGIN");
        
    }
    @Override
    public void menu(Travel_agency agency){
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            System.out.println("employe mode");
            System.out.println("1.view tour ");
            System.out.println("2.book tour ");
            System.out.println("3.view bookings ");
            System.out.println("4.search tour ");
            System.out.println("5.search booking");
            System.out.println("6.logout ");
            choice=input.nextInt();
            
            if(choice==1){
                agency.viewtour();
            }
            if(choice==2){
             int id;
             int tour_id;
             String customer_name;
             String customer_contact;
                System.out.println("enter booking id");
                id=input.nextInt();
                
                System.out.println("enter tour id");
                tour_id=input.nextInt();
                input.nextLine();
                
                System.out.println("enter customer name");
                customer_name=input.nextLine();
                
                System.out.println("enter customer contact");
                customer_contact=input.nextLine();
                
                Booking b =new Booking(id,tour_id,customer_name,customer_contact);
                agency.addbooking(b);
                
            }
            if(choice==3){
                agency.viewbooking();   
            }
            if(choice==4){
                int id;
                System.out.println("enter tour id to serch id");
                id=input.nextInt();
                agency.searchtour(id);
            }
            if(choice==5){
                int id;
                System.out.println("enter the booking id to search booking");
                id=input.nextInt();
                agency.searchbooking(id);   
            }
            
        }while(choice!=6);
    }
}
                
            
            
        
        
        
            
        
    
    

