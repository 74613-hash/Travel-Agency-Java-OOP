package newpackage;
import java.util.Scanner;
public class Admin extends User{
    
    
    @Override
    public void login(){
        System.out.println("ADMIN LOGIN");
       
        
    }
    
    @Override
    public void menu(Travel_agency agency){
        int choice;
        Scanner input=new Scanner(System.in);
        do {

            System.out.println("\n---- ADMIN MENU --=");
            System.out.println("1. View Tours");
            System.out.println("2. SEARCH TOUR");
            System.out.println("3. add tour");
            System.out.println("4. delete tour");
            System.out.println("5. view booking"); 
            System.out.println("6. search booking");
            System.out.println("7. cancel booking");
            System.out.println("8. view sales");
            System.out.println("9. modify tour");
            System.out.println("10. Logout");
            choice = input.nextInt();
           

        if(choice == 1)
        {
            agency.viewtour();
        }
        if(choice==2)
        {
            int id;
            System.out.println("enter tour id to serch id");
            id=input.nextInt();
            agency.searchtour(id);
        }
        if(choice==3){
            int id;
            String name;
            String destination;
            String hotel;
            double price;
            int seats;
            
            System.out.println("enter Tour iD : ");
            id = input.nextInt();
            input.nextLine();
            System.out.println("enter Tour name : ");
            name = input.nextLine();
            
            System.out.println("enter destination : ");
            destination = input.nextLine();
            
            System.out.println("enter price : ");
            price = input.nextDouble();
            input.nextLine();
            
            System.out.print("enter hotel : ");
            hotel = input.nextLine();
            
            System.out.print("enter total seats : ");
            seats = input.nextInt();
        
            Tour t = new Tour(id,name,destination,price,hotel,seats,0);
            agency.addtour(t);   
        }
        if(choice==4){
            int id;
            System.out.println("ENTER TOUR ID TO DELETE THE TOUR ");
            id=input.nextInt();
            agency.removetour(id);
        }
        if(choice==5){
            agency.viewbooking();
        }
        if(choice==6){
            int id;
            System.out.println("enter booking id to serach booking");
            id=input.nextInt();
            agency.searchbooking(id);
        }
        if(choice==7){
            int id;
            System.out.println("enter booking id to cancel booking");
            id=input.nextInt();
            agency.removebooking(id);
        }
        if(choice==8){
            agency.viewsales();
        }
        if(choice==9){
            int id;
            double new_price;
            String new_destination;
            String new_hotel;
            
            System.out.println("enter tour id to modify");
            id=input.nextInt();
            
            System.out.println("enter new price");
            new_price=input.nextDouble();
            input.nextLine();
            
            System.out.println("enter new distination");
            new_destination=input.nextLine();
            
            
            System.out.println("enter new hotel");
            new_hotel=input.nextLine();
            
            agency.modifytour(id, new_price, new_destination, new_hotel);
            
        }
        
}
while(choice != 10);
         
        
    }
    
}
