public  class polymorphism4 {
    String vehicle;
    String type;
    String color;

     polymorphism4(String vehicle, String type, String color) {
        this.vehicle = vehicle;
        this.type = type;
        this.color = color;
    }

    polymorphism4(){
         color="black";
    }

    public static void main(String[] args) {
        polymorphism4 poly=new polymorphism4();
        System.out.println(poly.color);

        polymorphism4 poly2=new polymorphism4("car","sedan","black");
        System.out.println(poly2.type);

    }
}


//polymorphism is basically the same type of functions with nane  but different in work and they are used according to there requirement there are two type of polymorphism they are run time and compile time
//above is the example of the compile time polymorphism as  it decides which constructor to use at compile time parameterized or non parameterized
