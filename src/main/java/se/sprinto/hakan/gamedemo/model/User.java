package se.sprinto.hakan.gamedemo.model;

public class User {
    private String name;
    private boolean ringFound;


    public User(String name) {
        this.name = name;
    }

    public boolean isRingFound() {
        return ringFound;
    }

    public void setRingFound(boolean ringFound) {
        this.ringFound = ringFound;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", ringFound=" + ringFound +
                '}';
    }
}
