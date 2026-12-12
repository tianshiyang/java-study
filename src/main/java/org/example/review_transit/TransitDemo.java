package org.example.review_transit;

public class TransitDemo {
    static void main() {
        RegularFare regularFare = new RegularFare("小明", 400);
        regularFare.pay(10);
        regularFare.pay(11);
        regularFare.pay(0);
        regularFare.pay(1);

        StudentFare studentFare = new StudentFare("小红", 150);
        studentFare.pay(11);
    }
}
