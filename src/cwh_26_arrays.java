public class cwh_26_arrays {
    public static void main(String[] args) {
        /* int [] marks = {99, 94, 89, 80, 70};
       float [] marks = {99.8f, 94.5f, 89.5f, 80, 70};

       System.out.println(marks.length);
       System.out.println(marks[0]);
        String [] students = {"Sandeep", "Khushi", "Jaxx","Harry" };
        System.out.println(students.length);
        System.out.println(students[0]);
         */

        int[] marks = {99, 94, 89, 80, 70};
        //System.out.println(marks.length);
        // Displaying the Array Naive way
        System.out.println("Printing using Naive way");
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        // Displaying the Array
        System.out.println("Printing using for loop");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);
        }
        // Quick Quiz: Displaying the Array in reverse order (for loop)
        System.out.println("Printing using for loop in reverse order");
        for (int i = marks.length - 1; i >= 0; i--) {
            System.out.println(marks[i]);
        }

        // // Quick Quiz: Displaying the Array (for-each loop)
        System.out.println("Printing using for-each loop");
        for(int element: marks){
            System.out.println(element);
        }
    }
}