class VIP_Booking extends Booking
{
    boolean popcorn;
    boolean premiumSeat;

    public VIP_Booking(String n, int c,String movieName, int t, double p, boolean popcorn, boolean premiumSeat)
    {
        super(n ,c ,movieName, t, p);
        this.popcorn = popcorn ;
        this.premiumSeat = premiumSeat;
    }
    public void add_Extra_Charges()
    {
        if(popcorn)
        {
            bill += 500;
            System.out.println("Popcorn Charges :  500");
        }
        else
        {
            System.out.println("Popcorn Charges : 0");
        }
        if(premiumSeat)
        {
            bill += 1000;
            System.out.println("Premium Seat Charges : 1000");
        }
        else
        {
            System.out.println("Premium Seat Charges : 0");
        }
    }
}
