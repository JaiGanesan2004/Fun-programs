import java.util.List;
import java.util.ArrayList;

public class Taxi {
  private int taxiId;
  private char currSpot;
  private int freeTime;
  private int earnings;
  private List<Booking> bookings;

  Taxi(int id){
    this.taxiId = id;
    this.currSpot='A';
    this.freeTime = 0;
    this.earnings = 0;
    bookings = new ArrayList<>();
  }

  public boolean isFree(char pickUp, int pickUpTime){
    int travelTime = Math.abs(currSpot-pickUp);
    return (freeTime+travelTime) <= pickUpTime? true : false;
  }

  public void assignBookings(Booking a){
    bookings.add(a);
  }

  public int getTaxiId(){
    return taxiId;
  }

  public char getCurrentSpot(){
    return currSpot;
  }

  public int getFreeTime(){
    return freeTime;
  }

  public int getEarnings(){
    return earnings;
  }

  public List<Booking> getBookings(){
    return bookings;
  }

  public void setFreeTime(int freeTime){
    this.freeTime = freeTime;
  }

  public void setEarnings(int amount){
    this.earnings = amount;
  }

  public void setCurrentSpot(char s){
    this.currSpot = s;
  }
}
