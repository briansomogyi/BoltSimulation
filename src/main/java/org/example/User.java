package org.example;

abstract class User {
    protected String name;
    protected int location;
    protected RideSharingMediator mediator;

    public User(String name, int location, RideSharingMediator mediator) {
        this.name = name;
        this.location = location;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public int getLocation() {
        return location;
    }
}
