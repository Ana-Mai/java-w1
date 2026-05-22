/*
COEN 352
Name: Ana-Mai Moreno
Student ID: 40255698 
TUTORIAL WEEK 1
*/
public class Student {
    //1. One data member 
    int id;   

    //2. Constructor that receives integer parameter and initializes the object's id using "this"    
    Student (int id){
        this.id = id;
    }

    //4. Static method (returns sum of two integers)
    static int add (int a, int b){
        return a + b;
    };

    //3. Main
    public static void main (String[] args){
        //Create Student object using "new" and store in a reference variable named "st"
        Student st = new Student(10);
        //Print student's id
        System.out.println(st.id);

        //5. "assert" statement
        assert add(2,3) == 5: "Failed Assertion"; 
    };

      
}

