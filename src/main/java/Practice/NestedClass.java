package Practice;

public class NestedClass {
    public static void main(String[] args) {
        UniverSity univerSity = new UniverSity();
        UniverSity.Department department = univerSity.new Department();
        department.demo();
    }
}

class UniverSity{
    class Department{
        public void demo(){
            System.out.println("Welcome to Department");
        }
    }
}
