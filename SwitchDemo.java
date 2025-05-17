public class SwitchDemo {
    public static void main(String[] args) {
        int day = 3; // Declare an integer variable day and assign it a value of 3
        String dayName; // Declare a string variable dayName to hold the name of the day

        // Use a switch statement to determine the name of the day based on its number
        switch (day) {
            case 1:
                dayName = "Monday"; // If day is 1, set dayName to "Monday"
                break;
            case 2:
                dayName = "Tuesday"; // If day is 2, set dayName to "Tuesday"
                break;
            case 3:
                dayName = "Wednesday"; // If day is 3, set dayName to "Wednesday"
                break;
            case 4:
                dayName = "Thursday"; // If day is 4, set dayName to "Thursday"
                break;
            case 5:
                dayName = "Friday"; // If day is 5, set dayName to "Friday"
                break;
            case 6:
                dayName = "Saturday"; // If day is 6, set dayName to "Saturday"
                break;
            case 7:
                dayName = "Sunday"; // If day is 7, set dayName to "Sunday"
                break;
            default:
                dayName = "Invalid Day"; // If none of the cases match, set dayName to "Invalid Day"
        }

        System.out.println("Day: " + dayName); // Print the name of the day
    }
}
