import java.util.Scanner;
public class cwh_19_ps4 {
    public static void main(String[] args) {
        // Question1 : What will be the output of this program
        //int a = 11;
        //if(a==11){
        //System.out.println(a);
        // }
        // Question2 :
       /* byte m1, m2, m3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your marks in Physics");
        m1 = sc.nextByte();

        System.out.println("Enter Your marks in Chemistry");
        m2 = sc.nextByte();

        System.out.println("Enter Your marks in Mathematics");
        m3 = sc.nextByte();
        float avg = (m1 + m2 + m3) / 3.0f;
        System.out.println("Your Overall percentage is: " + avg);
        if (avg >= 40 && m1 >= 33 && m2 >= 33 && m3 >= 33) {
            System.out.println("Congratulations, You have been promoted");
        } else {
            System.out.println("Sorry, You have not been promoted");
        }*/
        // Question 3
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your income Lakhs per annum");
        float tax = 0;
        float income = sc.nextFloat();
        if (tax < 2.5) {
            tax = tax + 0;
        } else if (income > 2.5f && income < 5f) {
            tax = tax + 0.05f * (income - 2.5f);

        } else if (income > 5f && income < 10.0f) {
            tax = tax + 0.05f * (5.0f - 2.5f);
            tax = tax + 0.02f * (income - 5f);

        } else if (income > 10.0f ) {
            tax = tax + 0.05f * (5.0f - 2.5f);
            tax = tax + 0.02f * (10.0f - 5f);
            tax = tax + 0.03f * (income - 10.0f);
        }
        System.out.println("The total tax paid by the employee is: " + tax);
    }
}
