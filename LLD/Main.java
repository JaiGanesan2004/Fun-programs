public class Main {
  public static void main(String[] args) {
    Customer c1 = new Customer(1,'A','C',10);
    Customer c2 = new Customer(2,'B','D',11);
    Customer c3 = new Customer(3,'D','B',8);

    BookingSystem BS = new BookingSystem(5);

    BS.bookTaxi(c1);
    BS.bookTaxi(c2);
    BS.bookTaxi(c3);

    BS.displayTaxi();
  }
}
