Key points to remember:
-----------------------
A subclass inherits all the members (fields, methods, and nested classes) from its superclass. Constructors are not
members,so they are not inherited by subclasses, but the constructor of the superclass can be invoked from the subclass.

Object class:
-----------
The Object class, defined in the java.lang package, defines and implements behavior common to all classes—including the
ones that you write. In the Java platform, many classes derive directly from Object, other classes derive from some of those classes, and so on, forming a hierarchy of classes.
toString()
clone()
equals()
hashcode()
getClass()

Overriding:
-----------
An instance method in a subclass with the same signature (name, plus the number and the type of its parameters) and return 
type as an instance method in the superclass overrides the superclass's method.

Hiding:
----------
If a subclass defines a static method with the same signature as a static method 
in the superclass, then the method in the subclass hides the one in the superclass.

Interface methods:
--------------------
Instance methods are preferred over interface default methods.
Java uses a strict priority order when a class inherits methods from multiple places:
- Class methods (from superclass)
- Default methods (from interfaces)
- Abstract methods (must be implemented

Modifier:
-----------------
The access specifier for an overriding method can allow more, but not less, access than the overridden method. For example, a protected instance method in the superclass can be made public, but not private, in the subclass.


Polymorphism:
--------------
means one object, many forms. In Java, it’s the ability for a single reference type to point to objects of different actual types and for the correct method to run based on the object’s real type, not the reference type.

Polymorphism in the shortest, exam‑ready form:

---

### **Polymorphism — short notes**

- **Meaning:** One reference, many forms. A parent type can refer to child objects.

- **Runtime polymorphism (overriding):**  
  Method call decided at **runtime** based on the object’s actual type.
  ```java
  Animal a = new Dog();
  a.speak();   // Dog’s speak()
  ```

- **Compile‑time polymorphism (overloading):**  
  Same method name, different parameters.  
  Decided at **compile time**.

- **Why useful:**  
  Enables flexible, extensible code; supports interface‑based programming.

- **Key rule:**  
  Reference type decides **what can be called**.  
  Object type decides **which implementation runs**.

If you want, I can give you a 2–3 line memory trick to remember this instantly.

Super keyword, final keyword
------------------------------

An abstract class is a class that is declared abstract—it may or may not include abstract methods. Abstract classes cannot be instantiated, but they can be subclassed.

