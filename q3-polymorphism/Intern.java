// Name: Ernestina Opoku 
// Student ID: 22483309
// Question 3: Polymorphism

public class Intern extends Employee {
    public static final double STIPEND = 1200.00;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}