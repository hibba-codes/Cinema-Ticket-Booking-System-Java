public class Main
{
    public static void main(String[] args)
    {
        double totalCinemaRevenue = 0;
        VIP_Booking[] Customer = new VIP_Booking[5];

        Customer[0] = new VIP_Booking("Hibba Iqbal" , 101,
                "(Avengers) End Game",2, 2000,
                true, false);

        Customer[1] = new VIP_Booking("Arooba Arshad" , 103,
                "KGF2",2, 2000,
                false, false);

        Customer[2] = new VIP_Booking("Imran khan" , 111,
                "Spiderman",5, 5000,
                true, true);

        Customer[3] = new VIP_Booking("Umima Afsha" , 120,
                "Leo",3, 4500,
                false, true);

        Customer[4] = new VIP_Booking("Kashaf Kamboh" , 131,
                "Golmal Again",2, 1000,
                false, false);

        System.out.println("\n========Cinema Ticket Booking System========\n");
        for(int i = 0; i < Customer.length; i++)
        {
            Customer[i].show_customer_Information();
            Customer[i].show_Booking_Info();
            Customer[i].calculate_Bill();
            Customer[i].add_Extra_Charges();
            System.out.println("Total Bill : " + Customer[i].bill);
            if(Customer[i].bill > 15000)
            {
                System.out.println("Customer Type : Premium");
            }
            else
            {
                System.out.println("Customer Type : Regular");
            }
            System.out.println("\n===========================================\n");
            totalCinemaRevenue += Customer[i].bill;
        }
        System.out.println("Total Cinema Revenue = " + totalCinemaRevenue);
        System.out.println("\n===========================================");
    }
}
