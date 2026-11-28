package org.example.task1;

public interface AirportElement {
    void accept(AirportVisitor visitor);
    String getStatusSnapshot();
}