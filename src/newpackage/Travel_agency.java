package newpackage;
import java.util.ArrayList;

public class Travel_agency {
    ArrayList <Tour> tour = new ArrayList<>();
    ArrayList <Booking> booking = new ArrayList<>();
    
    
    
    ////////////TOUR methods//////////////
    public void addtour(Tour t){
       tour.add(t);
        System.out.println("tour added");
    }
    
    
 public void viewtour(){
     for(Tour t:tour){
         t.displaytour();
     }
 }
 public void searchtour(int id){
     for(Tour t : tour){
         
         if(t.getid()==id){
             System.out.println("Tour found");
             t.displaytour();
             return;
         }
     }
     System.out.println("TOOUR DOES NOT EXSIT");
 }
  
 public void removetour(int id){
    for(Tour t : tour){
        if(t.getid()==id){
           tour.remove(t);
            System.out.println("TOUR REMOVED");
            return;
            
        }
    }
     System.out.println("TOUR NOT FOUND");
 }
    
 
 
 //// BOOKING METHODS/
 
 public void addbooking(Booking b){
     for(Tour t : tour){
         if(t.getid()==b.gettourid())
         {
             if(t.getbookedseats() < t.gettotalseats())
             {
             booking.add(b);
             System.out.println("BOOKING ADDED SUCCESFULY");
             t.increasebookedseats();
             }
             else
             {
                 System.out.println("SEATS not avlilable");
             }
             return;
             }
         
    }
     System.out.println("TOUR NOT FOUND");
 }
 
 
public void viewbooking(){
    if(booking.size()==0){
        System.out.println("there is no bookings");
        return;
    }
    for(Booking b:booking){
        b.booking_display();
    }
}
 
 public void searchbooking(int booking_id){
     for(Booking  b:booking){
         if(b.getbooking_id()==booking_id){
             System.out.println("BOOKING FOUND");
             b.booking_display();
             return;
         }
     }
     System.out.println("BOOKIN NOT FOUND"); 
 }
  public void removebooking(int booking_id){
      for(Booking b:booking){
          if(b.getbooking_id()==booking_id){
              System.out.println("BOOKING FOUND");
              b.booking_display();
             booking.remove(b);
              System.out.println("BOOKING REMOVED");
              return;
          }
      }
      System.out.println("BOOKING NOT FOUND");
  }
 
  //// view sales
  public void viewsales(){
      double sales=0;
      double total_sales=0;
      
      for(Tour t: tour){
          sales=t.getbookedseats()*t.gettourprice();
          System.out.println(t.getid() +"sales = "+ sales);
          total_sales=total_sales+sales;
      }
      System.out.println("Total sales =  " +total_sales);
  }
  
  ////////modifytour//
  public void modifytour(int id,double new_price,String new_destination,String new_hotel){
      for(Tour t:tour){
          if(t.getid()==id){
              t.settourprice(new_price);
              t.settour_destination(new_destination);
              t.sethotel(new_hotel);
              System.out.println("tour updated");
              return;
          }
      }
      System.out.println("tour not found");
  }
      
      
  }
  
  
  
  
  
  
  
  
  
  
  
  
  
  


