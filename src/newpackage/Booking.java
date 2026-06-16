package newpackage;

public class Booking {
    private int booking_id;
    private int tour_id;
    private String customer_name;
    private String customer_contact;
    
    ////constructor
    
    
    public Booking(int booking_id,int  tour_id,String customer_name,String customer_contact){
     
        this.booking_id=booking_id;
        this.tour_id=tour_id;
        this.customer_name=customer_name;
        this.customer_contact=customer_contact;
        
    }
    /////////BOOKING DISPALY METHODSS
    public void booking_display(){
        System.out.println("BOOKING ID         :   "+this.booking_id);
        System.out.println("TOUR ID            :   "+this.tour_id);
        System.out.println("CUSTOMER NAME      :   "+this.customer_name);
        System.out.println("CUSTOMER CONTACT   :   "+this.customer_contact);
    }
    
    ///////////GETBOOKING ID METHOD/
     public int getbooking_id(){
         return this.booking_id;
     }
     
     public int gettourid(){
         return this.tour_id;
     }
      
    
    
}
