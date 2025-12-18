public class inheritence extends classes.car {
    private String type;

    public inheritence(int seats, String color, String company, String type) {
        super(seats, color, company);
        this.type = type;
    }

    public static void main(String[] args) {
        inheritence car2=new inheritence(4,"red","toyota","suv");
        System.out.println(classes.car.stearing);
    }

}
//inheritance means to inherit the workings of the parent classes
//in inheritance th main concept is the use of "SUPER" keyword
//press control+super keyword then see where all it takes