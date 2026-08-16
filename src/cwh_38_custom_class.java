class Employee{
    int id;
    String name;
}
public class cwh_38_custom_class {
    public static void main(String[] args) {
        System.out.println("This is our custom class");
        Employee sandeep = new Employee(); // Instantiating a new Employee object
        // setting properties
        sandeep.id = 49;
        sandeep.name = "Rajputsandeep";
        System.out.println(sandeep.id);
        System.out.println(sandeep.name);

    }
}
