public class prob1 {
    static class BoardingPass {
        private String seatnumber;
        private String gate;
        public BoardingPass(String seatnumber, String gate){
            this.seatnumber=seatnumber;
            this.gate=gate;
        }
        public String toString(){
            return "Seat Number: "+seatnumber + ", Gate: "+gate;
        }
    }
    static class Flight{
        private String flightID;
        private String destination;
        private BoardingPass boardingpass;
        public Flight(String flightID, String destination, String seatNumber, String gate){
            this.flightID=flightID;
            this.destination=destination;
            this.boardingpass=new BoardingPass(seatNumber, gate);
        }
        public String toString(){
            return "Flight ID: "+flightID+", Destination: "+destination+", Boarding Pass: "+boardingpass;
        }
    }
    public static void main(){
            Flight flight=new Flight("HY101", "London", "12A","G5");
            System.out.println(flight);
            flight=null;

        }
    }


