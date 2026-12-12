package org.example.review_transit;

public class RegularFare implements FarePolicy {
    @Override
    public int fareFor(int kilometers) {
        return kilometers <= 10 ? 200 : 300;
    }
}
