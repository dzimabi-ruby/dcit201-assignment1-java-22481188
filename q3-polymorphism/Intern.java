// Name: DZIMABI RUBY
// Student ID: 22481188
// Question 3
public class Intern extends Employee{
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() { return "Intern"; }
}
