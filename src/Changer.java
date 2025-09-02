public class Changer {
    private double change;
    int[] cvalues;
    String[] cNames;

    public Changer(double purchaseAmount, double paymentAmount, double tolerance) {
        this.change = (paymentAmount * 100) - (purchaseAmount * 100) + tolerance;
       cvalues = new int[]{5000, 2000, 1000, 500, 100, 25, 10, 5, 1};
       cNames = new String[]{
           "Fifties", "Twentys", "Tens", "Fives", "Ones",
                   "Quarters", "Dimes", "Nickels", "Pennies"
        };
    }
    public void printChange(){
        for (int i = 0; i < cvalues.length; i++) {
            int count;

            if(change >= cvalues[i]) {
                count = (int) change / cvalues[i];
                System.out.println(count + " " + cNames[i]);
                change = change - (cvalues[i] * count);
            }
        }
    }
}
