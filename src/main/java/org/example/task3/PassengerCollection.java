package org.example.task3;

public interface PassengerCollection {
    PassengerIterator createBoardingIterator();
    PassengerIterator createCateringIterator();
    PassengerIterator createSecurityIterator();
}