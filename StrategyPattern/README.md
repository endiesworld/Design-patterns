# The Strategy Pattern

The Strategy Pattern defines a family of algorithms,
encapsulates each one, and makes them interchangeable.
Strategy lets the algorithm vary independently from clients that
use it.

## Steps to Implement the Strategy Pattern
1. Define a Strategy interface that declares a method for executing the algorithm.
2. Create concrete Strategy classes that implement the Strategy interface.
3. Create a Context class that uses a Strategy object to execute the algorithm.
4. Client code that configures the Context with a specific Strategy object.
5. The client code can change the Strategy object at runtime to alter the algorithm used by the Context.
6. The Context class should have a method to set or change the Strategy object.


**Note:** We’re using the Strategy Pattern to implement the various
behaviors of our ducks.” This tells you the duck behavior has
been encapsulated into its own set of classes that can be easily
expanded and changed, even at runtime if needed
