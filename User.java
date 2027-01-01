// Sirada Deelom 680610791
import java.time.LocalDate;

public class User {
    // protected: subclass (Admin) can use these directly
    protected String name;
    protected LocalDate dob;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    // Set dob with a LocalDate
    public void setDob(LocalDate dob) {
        // Accept only a past date, if not use today
        if(LocalDate.now().isAfter(dob))
            this.dob = dob;
        else
            this.dob = LocalDate.now();
    }

    // Set dob with year, month, date (overloading)
    public void setDob(int year, int month, int date) {
        // Change the 3 numbers into a LocalDate
        LocalDate tmp = LocalDate.of(year, month, date);
        if(LocalDate.now().isAfter(tmp))
            this.dob = tmp;
        else
            this.dob = LocalDate.now();
    }

    // Default constructor: no information given
    public User() {
        this.setName("Unknown");
        this.dob = LocalDate.now();
    }

    public User(String name, int year, int month, int date){
        this.setName(name);
        this.setDob(year, month, date);
    }

    public String getInfo() {
        return "Name : " + this.name + " , DOB : " + this.dob;
    }

    // Check if today is the user's birthday
    public boolean isBirthday() {
        LocalDate today = LocalDate.now();
        // Compare only month and day, because the year is different
        return today.getMonthValue() == this.dob.getMonthValue()
                && today.getDayOfMonth() == this.dob.getDayOfMonth();
    }

    // Return a message (we do not print inside this class)
    public String getBirthdayGreeting() {
        if (isBirthday())
            return "Happy birthday " + this.name + "!";
        else
            return "It is not " + this.name + "'s birthday today.";
    }
}