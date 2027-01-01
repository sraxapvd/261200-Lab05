// Sirada Deelom 680610791
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        int month = today.getMonthValue();
        int day = today.getDayOfMonth();

        User john = new User("John", 2004, month, day);
        Admin nicolas = new Admin("Nicolas", 1964, month, day);

        System.out.println(john.getBirthdayGreeting());
        System.out.println(nicolas.getBirthdayGreeting());
    }
}