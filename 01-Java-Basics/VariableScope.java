public class VariableScope {

    public static void main(String[] args) {

        int age = 22;

        if (age >= 18) {
            int votingAge = 18;

            System.out.println(age);
            System.out.println(votingAge);
        }

        System.out.println(age);

        // System.out.println(votingAge); // Error
    }
}