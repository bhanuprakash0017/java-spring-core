package car.example.autowire.constructor;


public class Car {

    Specification specification;

    public Car(Specification specification1) {
        this.specification = specification1;
    }

    public void setSpecification(Specification specification) {
        System.out.println("setter specification called");
        this.specification = specification;
    }

    public void displayDetails(){
        System.out.println("Car Details: " + specification.toString());
    }
}
