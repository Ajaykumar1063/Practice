1. What is JVM,JRE and JDK ?
A: JVM : Java Virtual Machine is an execution engine it is responsible for running java programs. 
          It Reads the compiled java code and executes it.
   JRE: Java Runtime Environment contains JVM and required libraries to run the Java applications.
   JDK : Java Development kit contains JRE and developer tools such as compiler, debugger and documentation tools.
   
   -as developers we use JDK to write and compile code and Production servers use jvm to run SpringBoot applications

2. What happens when a Java Program Runs?
A:  when we compile a java program the source code is converted to bytecode meaning .class file.
    when application starts JVM loads the class file and verifies and executes the Bytecode.
    - When we start as SpringBoot JAR file, JVM follows the same process before the application become available.

3. What is a classLoader?
A: ClassLoader is a JVM component that loads classes in to memory when they are needed.
     Instead of loading all classes at once, JVM loads them when they are required, which improves performance
      and reduce Memory usage.
      - When SpringBoot app starts, ClassLoader first loads the main application class and other required classes.
        Remaining classes can load later when they are actually used. Not every class is loaded at the exact same moment.

4. What are JVM Memory areas?
A: JVM divides its region of Memory into different ares to manage program execution efficienttly.
    Main Memory areas are: Heap , stack and Method Area.
    Heap stores objects and stack stores method calls and local variables and 
     Method area stores class related information.
     Understanding JVM Memory helps us troubleshoot OutOfMemoryError and performance issues.

5. What is Stack Memory and Heap Memory?
A: Stack Memory stores the method calls and local variables. Heap Memory stores the objects 
    which are created during program execution.
   Stack Memory is faster because it holds the temporary data and Heap Memory is Larger and stores 
     application objects.
    ex : Employee emp =  new Employee();
         emp reference -> stores in Stack. Employee object stores in Heap
     - Most business objects such as user , company , product stores in Heap Memory.

6. What is Garbage Collection?
A: Garbage Collection is a Jvm process that automatically removes objects that no longer in used by application.
    This helps free mermory and prevents unnecessary Memory usage.
    ex: Employee emp = new Employee();
        emp = null;
        now no reference points to that Employee object, so it becomes eligible for GC.
        GC does not delete it immediately. JVM decides when to run GC.
     - Spring Boot applications rely on Garbage Collection to manage Memory automatically.

7. What is OOP?
A: Object oriented Programming is programming approach(paradigm) where the sowtware is build using objects.
   An Object contains data and behaviour together, making application easier to maintain and extent.
    The Four main principles are : 
     - inheritance
     - Abstraction
     - polymorphism
     - encapsulation
     - Java and SpringBoot application are designed using OOP principles.

8. What is Abstraction?
A: Abstraction means hiding the implementation details and exposing only the requried functionality.
   This reduces the complexity and allows user to focus on what a class does.
    - Abstraction is achieved by using abstract classes and interface.
    ex: 
         interface PaymentService {
            void pay();
         }    
    - user only calls pay() without knowing the internal payment logic.
    - In project, service interface is abstraction. Controller calls the service method, it does not need DB logic.

9. What is encapsulation?
A: Encapsulation means keeping data and methods together inside a single class and controlling 
    access to the data. This protects object data from direct modification.
    - It is achieved by declaring class variables as private and setting public getters and setters.
       Dto's and Entity class used encapsulation.
    ex: 
      private int age;
       public void setAge(int age){
        this.age = age;
       }
        public int getAge(){
            return age;
        }
    - If salary is public, any class can set salary = -1. With private + setter we can add validation.

10. What is Inheritance?
A: Inheritance allows one class to inherit and reuse properties and methods of a parent class.
     It helps reduce code duplication and improves reusability.
     - It is achieved by using extends keyword
     ex: 
       public class Employee extends Person {}
     - Person class properties available to use in Employee class.
     - In project, many entities can extend BaseEntity for createdDate and updatedDate.

11. What is Polymorphism? Explain Overloading and Overriding.
A: Polymorphism means the same method can behave differently based on the object or parameters using it.
     It helps to write flexible and reusable code.
     It is achieved in 2 ways:

     1) Method Overloading = Compile time polymorphism
        - same method name, different parameters, in same class
        - return type can be different
        - access modifier can be different
        Ex:
          void pay(int amount){}
          void pay(int amount, String mode){}

     2) Method Overriding = Runtime polymorphism
        - child class gives new implementation of parent method
        - same method name and same parameters
        - return type should be same or covariant
        - access cannot be more strict than parent
        - child cannot throw new checked exception that parent method does not throw
        Ex:
          Payment payment = new CardPayment();
          payment.pay();
          payment = new UpiPayment();
          payment.pay();
          - Same pay() call, but implementation is different based on the object.

     - Spring DI also uses runtime polymorphism.
       We inject PaymentService interface, Spring gives CardPayment or UpiPayment object.

12. What is Association?
A: Association represents relationship between two independent objects.
   Both objects can exist separately even though they are connected.
   - It is a Has-A relationship. One object knows or uses another object.
   Ex: Employee belongs to a Department.
       Employee can exist without that Department, and Department can exist without that Employee.

13. What is Aggregation?
A: Aggregation is a type of Association where one object contains another object, but the child object 
    can still exist independently.
     - It is achieved by keeping the child object as instance variable, but child is created outside and given to parent.
   This is weak Has-A relationship.
   Ex: Department has many Employees.
       Employee emp = new Employee();
       department.addEmployee(emp);
       If Department is removed, Employee can still exist and join another Department.

14. What is composition?
A: composition is a strong relationship where child object is completely depend on parent object.
    if parent object is removed then the child object is also removed.
    - It is achieved by creating instance of one class inside of another class and 
        initializing inside the owners constructor.
    - Strong Has-A relationship. 
     Ex: class Address{
    String city;
   }  
   class Employee { 
     private String name;
     private final Address address;

     public Employee(){
        this.address = new Address();
     }
   }
     - Address is created inside Employee. Address is not shared. If Employee is gone, that Address is also gone.
     - In project, Order and OrderItem is composition. OrderItem is meaningful only inside that Order.

15. What is the difference between Interface and Abstract class?
A: Interface is a contract. It tells what a class must do. A class can implement many interfaces.
   Abstract class is a base class. It can have abstract methods and also normal methods with body.
   - Use interface when different classes should follow same behaviour, like PaymentService.
   - Use abstract class when child classes share common code, like BaseEntity or BasePayment with common validation.
   - Abstract class can have constructor. Interface cannot have constructor.
   - We cannot create object of abstract class or interface directly.
   Ex:
     abstract class Payment {
        Payment(){ }
        abstract void pay();
        void printReceipt(){ }
     }
     interface Refundable {
        void refund();
     }

16. What does static mean for variable and method?
A: static means that variable or method belongs to the class, not to one object.
   All objects share the same static variable.
   We can call static method using class name, without creating object.
   - static method cannot use this, because this means current object, and static method does not belong to one object.
   Ex:
     class Employee {
        static String company = "Socly";
        static void printCompany(){
           System.out.println(company);
        }
     }
     Employee.printCompany();
   - In Spring, utility methods are often static. But service beans are objects, not static, because Spring manages them.

17. What is final variable, final method and final class?
A: final variable: value cannot be changed after assignment. For object reference, we cannot point it to another object.
   final method: child class cannot override that method.
   final class: no class can extend it. String is a final class.
   Ex:
     final int age = 25;
     // age = 26; not allowed
     final Employee emp = new Employee();
     emp.setName("Ajay"); // allowed, object data can change
     // emp = new Employee(); not allowed, reference cannot change
   - We use final when we want constant value or we don't want anyone to change the behaviour.

18. Is Java pass by value or pass by reference?
A: Java is always pass by value.
   For primitive, method gets a copy of the value. Changing it inside method does not change original.
   For object, method gets a copy of the reference. Both references point to same object.
   So if we change object data inside method, caller can see that change.
   But if we assign new object to the parameter, caller still points to old object.
   Ex:
     void update(EmployeeDto dto){
        dto.setName("Ajay");      // caller sees this change
        dto = new EmployeeDto();  // caller does not see this, only local copy changes
     }
   - This is common interview trap. Java does not pass the object itself, it passes copy of reference.

19. Why Java does not support multiple inheritance with classes?
A: One class cannot extend two classes, because both parents can have same method, and child will not know which one to use.
   This is diamond problem.
   Java allows multiple inheritance using interfaces, because interface methods are implemented by the class.
   If two interfaces have same default method, class must override it and solve the conflict.
   Ex:
     class Employee extends Person {}          // allowed
     // class Employee extends Person, Staff {} // not allowed
     class Employee implements Payable, Refundable {} // allowed

20. What is this and super?
A: this means current object. We use it to refer current class variable or current constructor.
   super means parent object. We use it to call parent constructor or parent method.
   Ex:
     class Employee extends Person {
        private String name;
        Employee(String name){
           super();          // calls Person constructor
           this.name = name; // current object name
        }
     }
   - In constructor, super() must be first call if we write it. If we don't write, Java adds super() automatically.

21. Can we override private, static and final methods?
A: private method: cannot override. Child class can write same method name, but that is a new method, not overriding.
   static method: cannot override. If child writes same static method, it is method hiding, not overriding.
   final method: cannot override. Compile error if child tries.
   - Overriding works only for instance methods that are visible to child class.
   Ex:
     class Parent {
        private void show(){}
        static void print(){}
        final void save(){}
     }
     class Child extends Parent {
        private void show(){}  // not override
        static void print(){}  // hiding, not override
        // void save(){}       // compile error
     }

22. How do you make a class immutable?
A: Immutable means object data cannot change after creation. String is immutable.
   Steps:
   - make class final, so nobody can extend and change behaviour
   - make fields private and final
   - give only constructor, no setters
   - if field is object like List, return copy, not original list
   Ex:
     final class Employee {
        private final String name;
        private final List<String> skills;
        Employee(String name, List<String> skills){
           this.name = name;
           this.skills = new ArrayList<>(skills);
        }
        public String getName(){ return name; }
        public List<String> getSkills(){ return new ArrayList<>(skills); }
     }
   - Immutable objects are safe in multi thread and good as HashMap keys.

23. What is JIT and Metaspace? (short, extra for 5 YOE)
A: JIT means Just-In-Time compiler. JVM first interprets bytecode. Frequently used code is compiled to native machine code, so next time it runs faster.
   Metaspace is memory area for class metadata, like class name, methods, annotations. It is outside Heap.
   Before Java 8 this was PermGen. Now it is Metaspace and it can grow with native memory.
   - If application loads too many classes, we can get Metaspace OutOfMemoryError, not only Heap OOM.
   - Spring Boot loads many framework classes, so class metadata uses Metaspace.
