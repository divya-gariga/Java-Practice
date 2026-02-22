interfaces:
------------
-> An interface is a reference type, which means variables of an interface can refer to objects of any class that 
implements it.
-> Every variable in an interface is implicitly -> public static final
->Methods are public by default & You cannot reduce visibility (protected, private) for abstract methods
->“Static methods in interfaces belong to the interface itself, not to implementing classes.
->No. Interface methods cannot be protected.

Abstract & default methods → public only

Static methods → public or private

Private methods → allowed (Java 9+)

protected → never allowed in interfaces

->Default methods are defined with the default modifier, and static methods with the static keyword. All abstract, default, and static methods in an interface are implicitly public, so you can omit the public modifier.

