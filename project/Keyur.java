import java.util.*;

class Coach {
    String coachType;
    int totalSeats;
    int[] bookedSeats;

    public Coach(String coachType, int totalSeats) {
        this.coachType = coachType;
        this.totalSeats = totalSeats;
        this.bookedSeats = new int[totalSeats];
    }

    public String getCoachType() {
        return coachType;
    }

    public int getAvailableSeats() {
        int count = 0;
        for (int i = 0; i < totalSeats; i++) {
            if (bookedSeats[i] == 0) {
                count++;
            }
        }
        return count;
    }

    public int[] bookSeats(int numSeats) {
        int[] allocatedSeats = new int[numSeats];
        int count = 0;
        for (int i = 0; i < totalSeats; i++) {
            if (bookedSeats[i] == 0 && count < numSeats) {
                bookedSeats[i] = 1;
                allocatedSeats[count] = i + 1;
                count++;
            }
        }
        return allocatedSeats;
    }
}

class Ticket {
    static int pnrCounter = 100000001;
    int pnr;
    Train train;
    Passenger passenger;
    Coach coach;
    int[] seatNumbers;
    double totalPrice;

    public Ticket(Train train, Passenger passenger, Coach coach, int[] seatNumbers, double totalPrice) {
        this.pnr = pnrCounter++;
        this.train = train;
        this.passenger = passenger;
        this.coach = coach;
        this.seatNumbers = seatNumbers;
        this.totalPrice = totalPrice;
    }

    public void printTicket() {
        System.out.println(" Ticket Booked Successfully!");
        System.out.println("PNR: " + pnr);
        System.out.println(
                "Train: " + train.getTrainNumber() + " | " + train.getSource() + " to " + train.getDestination());
        System.out.println("Passenger: " + passenger.getName() + ", Age: " + passenger.getAge());
        System.out.println("Coach: " + coach.getCoachType() + " | Seats: " + Arrays.toString(seatNumbers));
        System.out.println("Total Price: " + totalPrice + " Rs.");
    }
}

class Passenger {
    String name;
    int age;

    public Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class Train {
    int trainNumber;
    String source, destination;
    Coach[] coaches;
    int trainNo;
    String trainName;
    String[] stations;
    int[] distance;

    public Train(int trainNumber, String source, String destination, Coach[] coaches, int trainNo, String trainname,
            String[] stations, int[] distance) {
        this.trainNumber = trainNumber;
        this.source = source;
        this.destination = destination;
        this.coaches = coaches;
        this.trainNo = trainNo;
        this.stations = stations;
        this.distance = distance;
    }

    public void train(String startPoint, String endPoint) {
        boolean startfound = false;
        boolean endfound = false;
        for (int i = 0; i < stations.length; i++) {
            if (stations[i].equals(startPoint)) {
                startfound = true;
            }
            if (startfound && stations[i].equals(endPoint)) {
                endfound = true;
            }
        }
        if (startfound && endfound) {
            System.out.println("train is found");
        } else {
            System.out.println("train is not found");
        }
    }

    public int getTrainNumber() {
        return trainNumber;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public Coach[] getCoaches() {
        return coaches;
    }

    public Ticket bookTicket(Passenger passenger, String coachType, int numSeats, int distance) {
        int seats = 0;
        if(coachType.equals("SL")){
            seats = 72;
        } 
        else if (coachType.equals("3A")) {
            seats = 48;
        }
        else if (coachType.equals("2A")) {
            seats = 48;
        } 
        else if (coachType.equals("1A")) {
            seats = 24;
        }
        Coach coach = new Coach(coachType, seats);
        for (int i = 0; i < coaches.length; i++) {
            if (coaches[i].getCoachType().equals(coachType)) {
                coach = coaches[i];
                break;
            }
        }
        if (coach != null) {
            int[] allocatedSeats = coach.bookSeats(numSeats);
            if (allocatedSeats.length == numSeats) {
                double pricePerKm;
                switch (coachType) {
                    case "SL":
                        pricePerKm = 1.0;
                        break;
                    case "3A":
                        pricePerKm = 2.0;
                        break;
                    case "2A":
                        pricePerKm = 3.0;
                        break;
                    case "1A":
                        pricePerKm = 4.0;
                        break;
                    default:
                        return null;
                }
                double totalPrice = distance * pricePerKm * numSeats;
                return new Ticket(this, passenger, coach, allocatedSeats, totalPrice);
            }
        }
        System.out.println(" No Seats Available!");
        return null;
    }
}

public class Keyur {
    public static void main(String[] args) {
        String[] s1 = { "Hapa", "Rajkot", "Viramgam", "Ahmedabad", "Nadiad", "Godhra", "Ratlam", "Kota", "Mathura",
                "New Delhi", "Jammu Tawi" };
        int[] dis1 = { 0, 76, 285, 323, 369, 485, 673, 939, 1263, 1404, 1980 };
        Coach[] coaches = new Coach[4];
        coaches[0] = new Coach("SL", 72);
        coaches[1] = new Coach("3A", 48);
        coaches[2] = new Coach("2A", 48);
        coaches[3] = new Coach("1A", 24);
        Train t1 = new Train(1, "startPoint", "endPoint", coaches, 1, "Train Name", s1, dis1);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Starting Point: ");
        String startPoint = sc.nextLine().trim();
        System.out.print("Enter Ending point: ");
        String endPoint = sc.nextLine().trim();

        t1.train(startPoint, endPoint);
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        Passenger passenger = new Passenger(name, age);
        System.out.println("If you want to go in Sleeper so enter SL");
        System.out.println("If you want to go in 3 Tier AC so enter 3A");
        System.out.println("If you want to go in 2 Tier AC so enter 2A");
        System.out.println("If you want to go in 1st Class AC so enter 1A");
        System.out.print("Enter Coach Type: ");
        String coachType = sc.nextLine();
        System.out.print("Enter Number of Passengers: ");
        int numSeats = sc.nextInt();
        System.out.print("Enter Distance in K.M.: ");
        int distance = sc.nextInt();

        Ticket ticket = t1.bookTicket(passenger, coachType, numSeats, distance);
        if (ticket != null) {
            ticket.printTicket();
        }
        sc.close();
    }
}