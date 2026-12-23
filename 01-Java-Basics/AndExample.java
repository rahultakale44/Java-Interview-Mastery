public class AndExample {

    public static void main(String[] args) {

        boolean admitCard = true;
        boolean validId = true;

        if (admitCard && validId) {
            System.out.println("Entry allowed");
        } else {
            System.out.println("Entry denied");
        }
    }
}