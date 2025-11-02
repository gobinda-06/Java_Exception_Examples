class Test {
    public static void main(String[] args) {
        int age = 78;
        int year_born = 2025 - 78; // logical error (no exception)
        System.out.println("Year born (logical error example): " + year_born);

        try {
            int a = 6 / 0; // runtime error (ArithmeticException)
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Hehe.........");
        } 
        catch (ArithmeticException e) {
            System.out.println("Haha........ ArithmeticException caught!");
        }

        System.out.println("Program continues...");
    }
}
