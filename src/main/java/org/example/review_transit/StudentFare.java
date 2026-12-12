package org.example.review_transit;

public class StudentFare implements FarePolicy {
    @Override
    public int fareFor(int kilometers) {
        return kilometers <= 10 ? 100 : 150;
    }
}
