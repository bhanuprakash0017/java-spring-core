package car.example.autowire.name;

public class Car {

    Specification specification1;

    public void setSpecification1(Specification specification) {
        System.out.println("setter specification called");
        this.specification1= specification;
    }

    public void displayDetails(){
        System.out.println("Car Details: " +specification1.toString());
    }
}
