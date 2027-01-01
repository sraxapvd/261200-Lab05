// Sirada Deelom 680610791
import java.time.LocalDate;

// Admin is a User, so it inherits from User
public class Admin extends User {
    public Admin(String name, int year, int month, int date) {
        super(name, year, month, date);
    }

    public Admin() {
        super();
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | User type: admin";
    }

    // Overloading: choose full or short information
    public String getInfo(boolean full) {
        // full = true shows all information and today's date
        if(full)
            return this.getInfo() + " " + LocalDate.now();
        else
            return "Name : " + this.name;
    }

    // Helper method: age = this year - birth year
    public int getAge() {
        return LocalDate.now().getYear() - this.dob.getYear();
    }

    // Override the method from User to add the age
    @Override
    public String getBirthdayGreeting() {
        // Get the normal message from User first
        String message = super.getBirthdayGreeting();

        // Add the age only when it is the birthday
        if (isBirthday())
            return message + " You are " + getAge() + " years old!";
        else
            return message;
    }
}