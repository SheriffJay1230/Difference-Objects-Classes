# Discussion 1: Difference Between Objects and Classes

Student: Jose Antigua
Student ID: 900966421

#Discussion Post

In Java, a class is like a blueprint or set of instructions. A class tells Java what things should look like and what it should do. It defines variables, which is the data, and methods, which are the actions it will take, but a class is not something you can use directly, it’s simply the blueprint. On the other hand, an object is a thing created from a class. It exists while the program is running. So, if a class is the blueprint for a structure, the object is the structure itself, built from said blueprint.
For example, if we created a class called Phone, the class may describe the phone's brand, model, and year, but it does not represent a specific phone. It can be written as:
Phone myPhone = new Phone("Apple", "iPhone", 2025);
With the object created, myPhone is now a real phone object in memory and we can use it and call its methods. According to Horstmann (2014), structures and behaviors of objects are defined by classes, while the data values of individual instances are represented by objects.
So, to summarize, the main differences are that a class is the definition, whereas an object is an instance and a class is the idea, whereas the object is the real example. Understanding these differences for Java programs are important because they are built by creating objects from classes.

## Reference

Horstmann, C. S. (2014). *Big Java: Late Objects* (2nd ed.). Wiley.