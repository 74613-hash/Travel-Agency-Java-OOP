
package newpackage;


public class Tour {
    ////variables /////////// 
 private int id;
 private String tour_name;
 private String tour_destination;
 private double tour_price;
 private String hotel;
private int total_seats;
private int booked_seats;
 
 ////////constructor non perimetrixed////////
 
 
 Tour(int id,String tour_name,String tour_destination,double tour_price,String hotel,int total_seats,int booked_seats ){
     this.id=id;
     this.tour_name=tour_name;
     this.tour_destination=tour_destination;
     this.tour_price=tour_price;
     this.hotel=hotel;
     this.total_seats=total_seats;
     this.booked_seats=booked_seats;
     
     
     
 }
 
 /////// getter
 public int  getid(){
     return this.id;
 }
 
 
 ///// setter//
 public void settourprice(double tour_price){
     this.tour_price=tour_price;
 }
 public void settour_destination(String tour_destination){
     this.tour_destination=tour_destination;
 }
 public void sethotel(String hotel){
     this.hotel=hotel;
 }
 
 
 
 public void displaytour(){
            System.out.println(" ID              :   "+this.id);
            System.out.println(" NAME            :   "+this.tour_name);
            System.out.println("DESTINATION      :   "+this.tour_destination);
            System.out.println("PRICE            :   "+this.tour_price);
            System.out.println("HOTEL            :   "+this.hotel);
            System.out.println("TOTAL SEATS      :   "+this.total_seats);
            System.out.println("BOOKED SETAS     :   "+this.booked_seats);
 }
 
 /////////// methods//
 
 ////getters
 public int gettotalseats() {
    return total_seats;
}

public int getbookedseats() {
    return booked_seats;
}

public double gettourprice() {
    return tour_price;
}
/////method
public void increasebookedseats() {
    booked_seats++;
}


}
