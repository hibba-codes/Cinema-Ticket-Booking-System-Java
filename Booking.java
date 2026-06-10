class Booking extends Person {
    String movieName;
    int tickets;
    double price;

    public Booking(String n, int c, String movieName, int t, double p) {
        super(n, c);
        this.movieName = movieName;
        this.tickets = t;
        this.price = p;
    }
    public void calculate_Bill() {

        bill = price * tickets ;
    }
    public void show_Booking_Info() {
        System.out.println("Movie Name : " + movieName);
        System.out.println("Tickets : " + tickets);
        System.out.println("Ticket Price : " + price);

    }
}
