import java.util.Scanner;

public class ParkingLot {

    public static void main(String[] args)
    {
        LotType parkingLot;
        Scanner sc=new Scanner(System.in);
        while(true)
        {
            System.out.println("1. for Bike \n 2. for Car \n 3. for Exit");
            int choice=sc.nextInt();
            if(choice==3)break;
            else if(choice==2)
            {
                parkingLot=CarParking.createparking(20);
            }
            else
            {
                parkingLot=BikeParking.createparking(10);
            }

            System.out.println("Enter Hours");
            int hours=sc.nextInt();
            System.out.println("Total Charges are: "+parkingLot.parkingcharge(hours));
        }
    }
}

interface LotType
{
  public  int parkingcharge(int a);
}
class CarParking implements LotType {
    static int parkingrate;
    static CarParking cp;

    private void carParking() {
        System.out.println("Created CarParking object");
    }

    public int parkingcharge(int hours) {
        return parkingrate * hours;
    }

    public static CarParking createparking(int rate) {
        parkingrate = rate;
        if (cp == null) {
            cp = new CarParking();
        } return cp;
    }
}

class BikeParking implements LotType {
    static int parkingrate;
    static BikeParking cp;

    private void BikeParking() {
        System.out.println("Created CarParking object");
    }

    public int parkingcharge(int hours) {
        return parkingrate * hours;
    }

    public static BikeParking createparking(int rate) {
        parkingrate = rate;
        if (cp == null) {
            cp = new BikeParking();
        } return cp;
    }
}

