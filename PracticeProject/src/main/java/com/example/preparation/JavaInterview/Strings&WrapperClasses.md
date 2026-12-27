1. What is String?
A: String is a class in java used to store and manipulate the text.
    Strings are immutable which means once a string object is created , its value cannot be changed.
    String is not a primitive type. It is a final class in java.lang package.
    Ex: String s = "Ajay";
    - Methods like toUpperCase() or concat() do not change original String. They return a new String.

2. What is immutable?
A: immutable means an objects state cannot be changed after its created.
   when we modify a string, java creates a new object instead of changing the existing one.
    Ex: String s = "Ajay"
        s = s + "V";
        here for s it creates new object. Old "Ajay" object is not changed.

3. Why String is immutable?
A: String is immutable to improve security , performance and thread safety.
    since String values cannot be changed so it is safe to share across all the threads.

    Main reasons:
    - String pool can reuse same object, because no one can change it for others.
    - hashCode is calculated once and cached, so String is fast as HashMap key.
    - Security: DB url, JWT token, file path cannot change after validation.
    - Thread safety: many threads can read same String without lock.

    Ex : Database url, jwt token, secret keys.

4. What is String pool?
A: String pool is a special memory inside the heap where java stores string literals.
    if the same string value already exists , java reuses the existing object instead of creating a new one.
     Ex: String s = "Ajay"
         String b = "Ajay"  -- both have same value so it reuses the same object.
         s == b is true, because both point to same pool object.

5. Difference between String literal and new String()?
A: A string literal uses the string pool but new String() always creates a new object.
     Ex: String s = "Ajay"
         String b = "Ajay" -- both have same value, both come from string pool, same object. s == b is true.

         String a = new String("Ajay"); -- this creates a new object in heap, even if "Ajay" already exists in pool.
         s == a is false, but s.equals(a) is true.

6. Difference between == and .equals()?
A: == is used to compare the object reference and .equals() compares the actual values of the object.
   For String, always use equals() to compare text. == only works by chance when both are same pool literals.
   Ex: String a = new String("Ajay");
       String b = new String("Ajay");
       a == b        -- false, different objects
       a.equals(b)   -- true, same text

       String c = "Ajay";
       String d = "Ajay";
       c == d        -- true, both from pool
       c.equals(d)   -- true

7. What is hashCode()?
A: HashCode returns an integer value that represents an object.
   Collections such as HashMap and HashSet use the hashCode to quickly locate objects.
   String hashCode is based on characters. Because String is immutable, hashCode is cached after first calculation.
   Ex: obj.hashCode();
       "Ajay".hashCode();

8. Why should equals() and hashCode() be overridden together?
A: If two objects are equal by .equals(), then they must return the same hashCode.
    Otherwise Collections like HashMap and HashSet may behave incorrectly.
    If equals is true but hashCode is different, HashMap can put them in different buckets and get() will fail.
    Ex: Employee e1 = new Employee(1);
        Employee e2 = new Employee(1);
    If equals() returns true, both objects should have the same hashCode().
    - Custom objects used as HashMap key must override both methods.

9. What is StringBuilder?
A: StringBuilder is mutable class used for modifying the strings efficiently.
    unlike String, it changes the same object instead of creating a new one. It is not thread safe.
    Use StringBuilder when we do many concatenations, like building JSON, CSV, or SQL in a loop.
    Ex: StringBuilder sb = new StringBuilder();
        sb.append("Java");
        sb.append(" Spring");

10. What is StringBuffer?
A:  StringBuffer is similar to StringBuilder but it is thread safe.
    Multiple threads can safely use StringBuffer at same time, because its methods are synchronized.
    It is slightly slower than StringBuilder.
    In normal Spring Boot request code, one thread usually builds the text, so StringBuilder is enough.
    Ex: StringBuffer sb = new StringBuffer();

11. String vs StringBuilder vs StringBuffer?
A: String is immutable and creates new object when value is changed.
    StringBuilder is mutable and provides best performance for string modification and updates the same object instead of creating new.
    StringBuffer is mutable but adds thread safety, so it is slightly slower compared to StringBuilder.

    String        -> immutable
    StringBuilder -> mutable + fast + not thread safe
    StringBuffer  -> mutable + thread safe + slower

12. What are Primitive & Non Primitive Data types?
A: In java there are 8 built-in predefined data types that store simple values directly in memory
    rather than as objects. They cannot have null value.
    Ex: byte, short, int, long, float, double, char, boolean.
        int age = 27.
    Non primitive data types store the reference of the object in the memory rather than actual value.
    They are created by programmers and they can store null value.
    Ex: String, Arrays, Classes, Interfaces, Enums, Record

13. What are Wrapper classes?
A:  Wrapper classes are the object representation of the actual primitive Data types.
     Each primitive data has corresponding wrapper class such as
     Ex: int -> Integer, long -> Long, double -> Double, char -> Character, boolean -> Boolean
     Collections like ArrayList, HashMap only store objects, not primitive data types.
     Wrapper provides additional utility methods like Integer.parseInt("27").
     Wrapper can be null. Primitive cannot be null.
     In DTO, we use Integer salary when value can be missing. int salary cannot tell missing vs 0.

14. What is Autoboxing and Unboxing?
A: Autoboxing is automatic conversion of primitive data type to Wrapper class. int -> Integer.
   Unboxing is the reverse conversion of wrapper class to primitive data type. Integer -> int.
   Ex: Integer num = 10;     // autoboxing
       int value = num;      // unboxing
   - If Integer num = null and we do int value = num, it throws NullPointerException.

15. Primitive vs Wrapper class?
A: Primitive stores actual value. Wrapper stores object.
   Primitive cannot be null. Wrapper can be null.
   Primitive cannot be used in collections. Wrapper can be used, like List<Integer>.
   Wrapper has methods like parseInt, valueOf, compareTo.
   Ex: List<Integer> numbers = new ArrayList<>();
       // List<int> is not allowed

16. What does intern() method do?
A: intern() returns the String from the pool.
   If pool already has same text, it returns that pool object.
   If not, it adds current text to pool and returns that reference.
   intern() does not change the original object. We must use the returned value.
   Ex: String a = new String("Ajay");
       String b = a.intern();
       b == "Ajay"   -- true
       a == "Ajay"   -- false
   - We still compare text with equals(). intern() is mainly for memory reuse, not for normal comparison.

17. How many objects are created?
A: String s1 = "Ajay";
      1 object in String pool, if "Ajay" is not already there.

   String s2 = new String("Ajay");
      1 new object in heap.
      "Ajay" literal also goes to pool if not already present.
      So first time this line can create 2 objects: pool object + heap object.

   String s3 = "Ajay";
      no new object if pool already has "Ajay".

18. Why is String a good HashMap key?
A: HashMap uses hashCode() first, then equals().
   String overrides both methods correctly based on characters.
   String is immutable, so after put(), key text cannot change.
   If key changes after put(), HashMap cannot find the value.
   String also caches hashCode, so lookup is fast.
   Ex: map.put("email", user);
       map.get(new String("email")); // finds value, because equals is true

19. Is String thread safe? Can we use String in switch?
A: Yes, String is thread safe because it is immutable. Many threads can read same String.
   Yes, String can be used in switch from Java 7.
   Switch uses hashCode() and equals() internally.
   Ex: switch(role) {
          case "ADMIN" -> ...
          case "USER"  -> ...
       }

20. How to compare String safely if value can be null?
A: If we write role.equals("ADMIN") and role is null, it throws NullPointerException.
   Safer way is to call equals on the literal, or use Objects.equals().
   Ex: "ADMIN".equals(role)     -- false if role is null, no NPE
       Objects.equals(role, "ADMIN")
   - In login or JWT role check, never use role == "ADMIN". DB or request value is usually new String, so == can fail.

21. What is Integer cache?
A: Integer caches values from -128 to 127.
   Autoboxing uses Integer.valueOf(), so same cached object is reused in that range.
   Outside that range, new Integer object is created.
   So never compare two Integer values with ==. Use equals().
   Ex: Integer a = 127;
       Integer b = 127;
       a == b        -- true, cached object

       Integer x = 128;
       Integer y = 128;
       x == y        -- false, different objects
       x.equals(y)   -- true

22. What is the difference between parseInt() and valueOf()?
A: Integer.parseInt("27") returns primitive int.
   Integer.valueOf("27") returns Integer object.
   valueOf uses cache for -128 to 127.
   Ex: int a = Integer.parseInt("27");
       Integer b = Integer.valueOf("27");

23. Why should we not concatenate String in a loop?
A: String is immutable. Every + creates a new String object.
   In a loop this creates many unused objects and becomes slow.
   Use StringBuilder.append() inside loop.
   Ex: String result = "";
       for(String s : list){
          result = result + s;   // slow
       }

       StringBuilder sb = new StringBuilder();
       for(String s : list){
          sb.append(s);          // better
       }

24. What is the output of this String comparison?
A: String a = "Ja" + "va";
   a == "Java"     -- true
   Because "Ja" + "va" is compile time constant, compiler joins it to "Java" and uses pool.

   String x = "Ja";
   String b = x + "va";
   b == "Java"     -- false
   Because x is variable, concat happens at runtime and creates new object.
   b.equals("Java") -- true

25. Difference between isEmpty() and isBlank()?
A: isEmpty() returns true only when length is 0.
   isBlank() returns true when String is empty or has only spaces. isBlank() came in Java 11.
   Ex: "".isEmpty()      -- true
       "   ".isEmpty()   -- false
       "   ".isBlank()   -- true
   - For request validation, isBlank() is better, because "   " is not a real value.
