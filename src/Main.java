//Name: Jose Antigua
//Student ID: 900966421

public class Main {

    public static void main(String[] args) {
        
        //In this case, Phone is a class, also known as the blueprint

        Phone myPhone = new Phone("Apple", "iPhone", 2025);
        Phone friendsPhone = new Phone("Samsung", "Galaxy", 2024);

        //Both myPhone and friendsPhone are objects

        myPhone.displayInfo();
        friendsPhone.displayInfo();
    }
}
