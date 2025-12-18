public class classes {
    public static void main(String[] args) {
        car car1=new car(4,"red","Honda");
        System.out.println(car.stearing);
    }
  static    class car{
        int seats;
        String color;
        String company;
        static String stearing="power";
      //constructor can be generated with ALT+INSERT
        public car(int seats, String color, String company) {
            this.seats = seats;
            this.color = color;
            this.company = company;
//above is parameterized constructor
        }
    }

}

// this is the basic class constructor code
//class means the format or step or the schema(in development language) is called classes
//object are the thing which is made following the class design schema whatever called
//class is always made outside the main function
//static means the common things for all
//we have  taken class static as with same reason what static means

// MOST IMPORTANT***
//STATIC CLASS DOES NOT DEPEND ON ANY OBJECT
//REASON:- static means same things for all (universal) means its value is already set so it does not need any object to run
// if there is no object and then also if you run program it will run and prints its value

