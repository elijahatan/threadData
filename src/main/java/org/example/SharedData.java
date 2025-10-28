package org.example;

class SharedData {
    int data;

    public synchronized void writeData(int value) {
        data = value;
        System.out.println("Thread_1 value:" +" " + value);
    }

    public synchronized void readData() {
        System.out.println("Thread_2 value:" + " " + data);
    }
}