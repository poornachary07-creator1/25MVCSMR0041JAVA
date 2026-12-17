package week3;

class Employee {
    int id;

    Employee() {
        this(10);
    }

    Employee(int id) {
        this.id = id;
    }
    void callAnotherMethod(){
        this.callMethod();
    }
    void callMethod(){
        System.out.println("calling method");
    }

    void act(Employee obj){
        System.out.println(obj.id);
    }

}


public class ThisNotes {
    public static void main(String[] args) {
        Employee obj = new Employee(123);
        obj.callMethod();

    }
}
