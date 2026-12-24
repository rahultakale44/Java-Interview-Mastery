public class OrExample {

    public static void main(String[] args) {

        boolean isStudent = false;
        boolean isSeniorCitizen = true;

        if (isStudent || isSeniorCitizen) {
            System.out.println("Discount available");
        } else {
            System.out.println("No discount");
        }
    }
}