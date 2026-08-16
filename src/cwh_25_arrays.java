public class cwh_25_arrays {
    public static void main(String[] args){
        /* Classroom of 500 students - You have to store marks of these 500 students
         You have 2 options:
        1. Create 500 variables
        2. Use Arrays
         */
        // There are three main ways to create an array in Java
        // 1. Declaration and memory allocation
        // int [] marks = new int[5];

        // 2. Declaration and then memory allocation
        // int [] marks;
        // marks = new int[5];
        // Initialization
        // marks[0] = 100;
        // marks[1] = 97;
        // marks[2] = 90;
        // marks[3] = 88;
        // marks[4] = 60;

        // 3. Declaration, memory allocation and initialization together
        int [] marks = {99, 94, 89, 80, 70};
        System.out.println(marks[4]);
    }
}
