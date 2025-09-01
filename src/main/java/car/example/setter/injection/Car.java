package car.example.setter.injection;

public class Car {

    Specification specification;

    public void setSpecification(Specification specification) {
        this.specification = specification;
    }

    public String displayDetails(){
        return specification.toString();
    }
}
