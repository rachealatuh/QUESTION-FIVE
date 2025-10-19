package question5_polymorphism;

public class Question5_Polymorphism {
    public static void main(String[] args) {
        // i) Create car loan objects
        CarLoan loan1 = new CarLoan(101, "Personal", 50000, "John Doe", "Lien123");
        CarLoan loan2 = new CarLoan(102, "Business", 75000, "Jane Smith", "Lien456");

        // ii) Assign values (already done in constructor)
        // iii) Assign value to car_lien (done in constructor, can also use setter)
        loan1.setCarLien("Lien123A"); // optional reassignment

        // iv) Display all values
        loan1.display();
        loan2.display();
    }
}
